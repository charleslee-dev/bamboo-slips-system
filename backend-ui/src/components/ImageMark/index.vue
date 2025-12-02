<template>
  <div>
    <el-row :gutter="20">
      <el-col :span="14">
        <div class="main">
          <div id="map"></div>
          <div class="button-wrap">
            <el-button type="text" class="el-icon-rank" @click="setMode('PAN')"
            >移動
            </el-button
            >
            <el-button
              type="text"
              class="el-icon-full-screen"
              @click="setMode('RECT')"
            >選擇
            </el-button
            >
            <el-button type="text" class="el-icon-refresh-left" @click="Revoke()"
            >撤銷
            </el-button
            >
            <!--            <el-button type="text" @click="getFeatures()">獲取標註數據</el-button>-->
          </div>
        </div>
      </el-col>
      <el-col :span="10">
        <el-table :data="marks" border size="small" empty-text="暫無標註信息">
          <el-table-column label="序號" align="center" type="index"/>
          <el-table-column label="漢字" align="center">
            <template slot-scope="scope">
              <image-preview :src="scope.row.image" :width="50" :height="50"/>
            </template>
          </el-table-column>
          <el-table-column label="漢字" align="center">
            <template slot-scope="scope">
              <el-input v-model="scope.row.chineseCharacter" placeholder="請輸入漢字" size="mini"/>
            </template>
          </el-table-column>
          <el-table-column label="釋文" align="center">
            <template slot-scope="scope">
              <el-input v-model="scope.row.annotation" placeholder="請輸入釋文" size="mini"/>
            </template>
          </el-table-column>
          <el-table-column label="位置" align="center">
            <template slot-scope="scope">
              {{ parseInt(scope.row.markPosition.split(",")[0]) }},
              {{ parseInt(scope.row.markPosition.split(",")[1]) }},
              {{ parseInt(scope.row.markPosition.split(",")[2]) }},
              {{ parseInt(scope.row.markPosition.split(",")[3]) }}
            </template>
          </el-table-column>
        </el-table>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import AILabel from "ailabel";
import deleteIcon from '../../assets/login/delete_icon.png'
import {cropImage} from "@/api/bambooSlips/bambooSlips";

export default {
  props: {
    initMarks: {
      type: Array,
      default: []
    },
    image: {
      type: String,
      default: ""
    },
    fontType: {
      type: Array,
      default: []
    }
  },
  data() {
    return {
      deleteIcon: deleteIcon,
      drawingStyle: {},
      mode: "",
      itemName: "",
      editId: "", //待填充圖形id
      deleteIconId: "delete01",
      gMap: null, //AILabel實例
      gFirstFeatureLayer: null, //矢量圖層實例(矩形，多邊形等矢量)
      allFeatures: null, //所有features
      marks: []
    };
  },
  watch: {
    mode(mode) {
      this.gMap.setMode(mode);
      this.setDrawingStyle();
    },
    marks(val) {
      this.$emit("getMarks", val)
    }
  },
  methods: {
    init(imgSize) {
      let that = this;
      const gMap = new AILabel.Map("map", {
        center: {x: imgSize.width / 2, y: imgSize.height / 2}, // 為了讓圖片居中
        zoom: imgSize.height * 2,
        mode: "PAN", // 繪製線段
        refreshDelayWhenZooming: true, // 縮放時是否允許刷新延時，性能更優
        zoomWhenDrawing: true,
        panWhenDrawing: true,
        zoomWheelRatio: 8, // 控制滑輪縮放縮率[0, 10), 值越小，則縮放越快，反之越慢
        withHotKeys: true, // 關閉快捷鍵
      });
      that.gMap = gMap;
      this.addEvent();
      // 圖片層添加
      const gFirstImageLayer = new AILabel.Layer.Image(
        "first-layer-image", // id
        {
          src: that.image,
          width: imgSize.width,
          height: imgSize.height,
          crossOrigin: false, // 如果跨域圖片，需要設置為true
          position: {
            // 左上角相對中心點偏移量
            x: 0,
            y: 0,
          },
        }, // imageInfo
        {name: "第一個圖片圖層"}, // props
        {zIndex: 5} // style
      );
      // 添加到gMap對象
      gMap.addLayer(gFirstImageLayer);
      // 添加矢量圖層
      const gFirstFeatureLayer = new AILabel.Layer.Feature(
        "first-layer-feature", // id
        {name: "第一個矢量圖層"}, // props
        {zIndex: 10} // style
      );
      this.gFirstFeatureLayer = gFirstFeatureLayer;
      gMap.addLayer(gFirstFeatureLayer);
      window.onresize = function () {
        this.gMap && this.gMap.resize();
      };
      if (this.initMarks.length > 0){
        this.initMark()
      }
    },
    initMark() {
      let that = this
      this.marks = this.initMarks
      this.setDrawingStyle()
      this.initMarks.forEach((mark ,index) => {
        that.addFeature({
          x: parseFloat(mark.markPosition.split(",")[0]),
          y: parseFloat(mark.markPosition.split(",")[1]),
          width: parseFloat(mark.markPosition.split(",")[2]),
          height: parseFloat(mark.markPosition.split(",")[3])
        }, "RECT", index + 1);
      })
    },
    setMode(mode) {
      this.mode = mode;
    },
    // 獲取所有features
    getFeatures() {
      this.allFeatures = this.gFirstFeatureLayer.getAllFeatures();
      console.log("--allFeatures--", this.allFeatures);
    },
    // 初始樣式
    setDrawingStyle() {
      let that = this
      this.drawingStyle = {strokeStyle: "red", lineWidth: 2};
      this.gMap.setDrawingStyle();
    },
    // 添加圖形
    addFeature(data, type, id) {
      console.log("data", data)
      let that = this;
      let drawingStyle = this.drawingStyle;
      const rectFeature = new AILabel.Feature.Rect(
        id, // id
        data, // shape
        {name}, // props
        drawingStyle // style
      );
      that.gFirstFeatureLayer.addFeature(rectFeature);
      this.getFeatures();
    },
    // 增加刪除圖標
    addDeleteIcon(feature, shape) {
      let gMap = this.gMap;
      let that = this;
      // 添加delete-icon
      const gFirstMarker = new AILabel.Marker(
        that.deleteIconId, // id
        {
          src: this.deleteIcon,
          width: 20,
          height: 20,
          position: {x: shape.x + shape.width, y: shape.y - 15}, // 矩形右上角 根據圖形動態調整
          offset: {
            x: 10,
            y: 0,
          },
        }, // markerInfo
        {name: "delete"} // props
      );
      gFirstMarker.events.on("click", (marker) => {
        // 首先刪除當前marker
        gMap.markerLayer.removeMarkerById(marker.id);
        // 刪除對應feature
        that.gFirstFeatureLayer.removeFeatureById(feature.id);
        this.marks.splice(feature.id - 1, 1)
      });
      gMap.markerLayer.addMarker(gFirstMarker);

    },
    // 刪除 刪除按鈕
    deIcon() {
      this.gMap.markerLayer.removeAllMarkers();
    },
    // 增加事件
    addEvent() {
      let that = this;
      let gMap = this.gMap;
      gMap.events.on("drawDone", (type, data) => {
        if (type == "CLEARMASK" || type == "DRAWMASK") {
          that.addFeature(data, type);
        } else {
          cropImage({
            url: this.image.replaceAll("/dev-api", ""),
            x: data.x,
            y: data.y,
            width: data.width,
            height: data.height
          }).then(res => {
            if (res.code === 200) {
              let mark = {
                image: res.data,
                markPosition: `${data.x},${data.y},${data.width},${data.height}`
              }
              this.marks.push(mark)
              that.addFeature(data, type, this.marks.length);
            }
          })
        }
      });
      // 雙擊編輯 在繪製模式下雙擊feature觸發選中
      gMap.events.on("featureSelected", (feature) => {
        this.editId = feature.id;
        //設置編輯feature
        gMap.setActiveFeature(feature);
        if (feature.type != "POINT") {
          // 增加刪除按鈕
          that.addDeleteIcon(feature, feature.shape);
        }
      });
      //右鍵 目前只針對點雙擊選中右鍵觸發
      gMap.events.on("featureDeleted", (feature) => {
        if (feature.type == "POINT") {
          // 根據id刪除對應feature
          that.gFirstFeatureLayer.removeFeatureById(feature.id);
        }
      });
      // 單機空白取消編輯
      gMap.events.on("featureUnselected", () => {
        // 取消featureSelected
        that.editId = "";
        that.deIcon();
        gMap.setActiveFeature(null);
      });
      // 更新完
      // gMap.events.on("featureUpdated", (feature, shape) => {
      //   console.log(feature);
      //   // 更新或者移動需要重新設置刪除圖標
      //   that.deIcon();
      //   feature.updateShape(shape);
      //   if (feature.type != "POINT") {
      //     that.addDeleteIcon(feature, shape);
      //   }
      // });
      // 刪除
      gMap.events.on("FeatureDeleted", () => {
        that.gFirstFeatureLayer.removeFeatureById(that.editId);
      });
    },
    //撤銷
    Revoke() {
      console.log("撤銷");
      this.getFeatures();
      this.allFeatures.pop();
      this.marks.pop();
      //刷新map
      this.gMap.refresh();
      console.log(this.allFeatures, "--所有操作--");
    },
    getImgSize(url) {
      return new Promise((resolve, reject) => {
        let imgObj = new Image()
        imgObj.src = url
        imgObj.onload = () => {
          resolve({
            width: imgObj.width,
            height: imgObj.height
          })
        }
      })
    },
  },
  mounted() {
    this.getImgSize(this.image).then(res => {
      this.init(res)
    })
  },
  beforeDestroy() {
    this.gMap.destroy();
  },
};
</script>

<!-- Add "scoped" attribute to limit CSS to this component only -->
<style>
.main {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

.button-wrap {
  display: flex;
  flex-direction: row;
  padding-top: 10px;
  position: relative;
  z-index: 99;
  width: 35%;
  justify-content: space-between;
}

#map {
  /* margin: 0 auto; */
  overflow: hidden;
  position: relative;
  height: 600px;
  width: 100%;
  border: 1px dashed #ccc;
}

.zoom-icon-wrapper {
  position: absolute;
  /* left: 20px; */
  /* top: 20px; */
  z-index: 1000;
}

.zoom-icon-plus {
  width: 30px;
  height: 30px;
  line-height: 20px;
  text-align: center;
  border: 3px solid #6495ed;
  font-size: 20px;
  border-top-left-radius: 6px;
  border-top-right-radius: 6px;
  color: #ff8c00;
  cursor: pointer;
}

.images {
  transition: 0.3s all;
}

.images:hover {
  scale: 1.01;
}
</style>
