<template>
  <div class="app-container home">

    <div style="height: 100%; width: 70%; margin-right: 10px;">
      <div style="width: 100%; height: 16%;display: flex; margin-bottom: 10px">
        <div class="card">
          <div style="font-size: 18px; color: grey">簡牘總數量</div>
          <div style="display: flex; justify-content: space-between; align-items: end">
            <div style="font-size: 26px; margin-top: 20px">
              <a>{{totalNumData.bambooSlipsNum}}</a>
              <span style="font-size: 18px;margin-left: 5px; color: grey">個</span>
            </div>
            <div>
              <img style="height: 40px" src="@/assets/index/shape1.png">
            </div>
          </div>
        </div>

        <div class="card" style="margin: 0 5px">
          <div style="font-size: 18px; color: grey">字形總數量</div>
          <div style="display: flex; justify-content: space-between; align-items: end">
            <div style="font-size: 26px; margin-top: 20px">
              <a>{{totalNumData.characterPatternNum}}</a>
              <span style="font-size: 18px;margin-left: 5px; color: grey">個</span>
            </div>
            <div>
              <img style="height: 40px" src="@/assets/index/shape2.png">
            </div>
          </div>
        </div>

        <div class="card" style="margin-right: 5px">
          <div style="font-size: 18px; color: grey">著作總數量</div>
          <div style="display: flex; justify-content: space-between; align-items: end">
            <div style="font-size: 26px; margin-top: 20px">
              <a>{{totalNumData.electronicRecordInfoNum}}</a>
              <span style="font-size: 16px;margin-left: 5px; color: grey">個</span>
            </div>
            <div>
              <img style="height: 40px" src="@/assets/index/shape1.png">
            </div>
          </div>
        </div>

        <div class="card">
          <div style="font-size: 18px; color: grey">文獻總數量</div>
          <div style="display: flex; justify-content: space-between; align-items: end">
            <div style="font-size: 26px; margin-top: 20px">
              <a>{{totalNumData.literatureResourceNum}}</a>
              <span style="font-size: 18px;margin-left: 5px; color: grey">個</span>
            </div>
            <div>
              <img style="height: 40px" src="@/assets/index/shape2.png">
            </div>
          </div>
        </div>
      </div>

      <div class="card" style="padding: 20px 10px 0 10px; height: 41%; margin-bottom: 10px">
        <div class="card-title">
          簡牘典藏統計
        </div>
        <div style="height: 90%">
          <div id="charts1" style="height: 100%; width: 110%; margin-left: -40px"></div>
        </div>
      </div>

      <div class="card"  style="padding: 20px 10px 0 10px; height: 41%; margin-bottom: 10px">
        <div class="card-title">
          簡牘檢索統計
        </div>
        <div style="height: 90%">
          <div id="charts2" style="height: 100%; width: 110%; margin-left: -40px"></div>
        </div>
      </div>
    </div>

    <div style="height: 100%; width: 30%;">
      <div class="card" style="height: 20%;margin-bottom: 10px; justify-content: space-between">
        <div class="card-title">
          快捷功能
        </div>
        <div style="height: 90%">
          <div style="display: flex; justify-content: space-around; height: 100%; align-items: end;">
            <router-link class="shortcut" v-for="(item, index) in shortcuts" :key="index" :to="item.to">
              <el-image
                style="width: 60px;margin-bottom: 10px"
                :src="item.img"
                fit="fill"></el-image>
              {{item.title}}
            </router-link>
          </div>
        </div>
      </div>

      <div class="card" style="height: 39%;margin-bottom: 10px">
        <div class="card-title">
          系統公告
        </div>
        <div v-if="notices1.length !== 0" class="notice">
          <div v-for="item in notices1" :key="item.id" style="margin-bottom: 10px" @click="openNotice(item, '系統公告')">
            <a class="a">
              <i class="el-icon-message">
              </i>{{item.noticeTitle}}
            </a>
          </div>
        </div>

        <el-empty v-else style="height: 90%" description="暫無系統公告"></el-empty>
      </div>

      <div class="card" style="height: 39%;">
        <div class="card-title">
          消息通知
        </div>
        <div class="notice" v-if="notices2.length !== 0">
          <div v-for="item in notices2" :key="item.id" style="margin-bottom: 10px" @click="openNotice(item, '消息通知')">
            <a class="a">
              <i class="el-icon-message">
              </i>{{item.noticeTitle}}
            </a>
          </div>
        </div>

        <el-empty v-else style="height: 90%" description="暫無消息通知"></el-empty>
      </div>
    </div>

    <el-dialog :title="title" :visible.sync="open" v-if="open"  width="70%"append-to-body>
      <div style="">
        <div style="font-size: 18px; font-weight: bold; color: red">
          {{notice.noticeTitle}}
        </div>
        <div style="margin: 10px 0; font-size: 14px; color: grey">
          <i class="el-icon-user" style="margin-right: 5px"/>
          <span>{{notice.createBy}}</span>
          <i class="el-icon-time" style="margin-left: 20px; margin-right: 5px"/>
          <span>{{notice.createTime}}</span>
        </div>
        <el-divider>
          {{title}}內容
        </el-divider>
        <div class="html">
          <editor v-model="notice.noticeContent" read-only/>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>

import * as echarts from 'echarts';
import img1 from '@/assets/index/111.png'
import img2 from '@/assets/index/222.png'
import img3 from '@/assets/index/333.png'
import img4 from '@/assets/index/444.png'
import {listNotice} from "@/api/system/notice";
import {bambooSlipsCount, searchCount, totalNum} from "@/api/index";
export default {
  name: "",
  data() {
    return {
      title: "",
      open: false,
      notice: {},
      shortcuts: [{
        title: '簡牘信息錄入',
        img: img1,
        to: '/bambooSlips/bambooSlips'
      }, {
        title: '簡牘信息審核',
        img: img2,
        to: '/bambooSlips/bambooSlipsAudit'
      }, {
        title: '簡牘信息發布',
        img: img3,
        to: '/bambooSlips/bambooSlipsRelease'
      }, {
        title: '簡牘信息查詢',
        img: img4,
        to: '/bambooSlips/bambooSlipsQuery'
      }],
      notices1: [],
      notices2: [],
      charts1: null,
      charts2: null,
      totalNumData: {},
    };
  },
  mounted() {
    this.$nextTick(() => {
      this.initCharts1()
      this.initCharts2()
    })
  },
  created() {
    this.getNotice()
    this.getTotalNum()
  },
  methods: {
    initCharts1() {
      bambooSlipsCount().then(res => {
        this.charts1 = echarts.init(document.getElementById('charts1'))
        let option = {
          tooltip: {
            trigger: 'axis',
            axisPointer: {
              type: 'shadow'
            }
          },
          xAxis: {
            type: 'category',
            data: res.data.dictData,
            offset: 20,
            axisLine: {
              show: false
            },
            axisTick: {
              show: false
            },
            axisLabel: {
              interval: 0
            }
          },
          yAxis: {
            type: 'value',
            splitLine: {
              show: false
            }
          },
          series: [
            {
              data: res.data.countData,
              type: 'bar',
              barWidth: '25%',
              itemStyle: {
                color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                  { offset: 0, color: '#f57e1d' },
                  { offset: 1, color: '#fff3ea' }
                ]),
                barBorderRadius: 50
              }
            }
          ]
        };
        this.charts1.setOption(option)
        window.addEventListener("resize", ()=>{
          this.charts1.resize();
          this.charts2.resize();
        })
      })
    },
    initCharts2() {
      searchCount().then(res => {
        this.charts2 = echarts.init(document.getElementById('charts2'))
        let option = {
          tooltip: {
            trigger: 'axis',
            axisPointer: {
              type: 'none'
            }
          },
          xAxis: {
            type: 'category',
            data: res.data.dateData,
            offset: 20,
            axisLine: {
              show: false
            },
            axisTick: {
              show: false
            },
            axisLabel: {
              interval: 0
            }
          },
          yAxis: {
            type: 'value',
            splitLine: {
              show: false
            }
          },
          series: [
            {
              data: res.data.countData,
              type: 'line',
              smooth: true,
              lineStyle: {
                width: 6,
                color: new echarts.graphic.LinearGradient(1, 0, 0, 0, [
                  { offset: 0, color: '#e4f1fb' },
                  { offset: 0.5, color: '#317fec' },
                  { offset: 1, color: '#e4f1fb' },
                ])
              }
            }
          ]
        }
        this.charts2.setOption(option)
      })
    },
    getNotice() {
      this.notices1 = []
      this.notices2 = []
      listNotice({pageSize: 9999}).then(res => {
        res.rows.forEach(r => {
          if (r.noticeType === '2'){
            this.notices1.push(r)
          } else {
            this.notices2.push(r)
          }
        })
      })
    },
    openNotice(data, title) {
      this.title = title
      this.notice = data
      this.open = true
    },
    getTotalNum() {
      totalNum().then(res => {
        this.totalNumData = res.data
      })
    }
  },
  beforeDestroy() {
    window.removeEventListener("resize", () => {
      this.charts1.resize()
      this.charts2.resize()
    })
  }
};
</script>

<style scoped lang="scss">

.home {
  position: absolute;
  height: 100%;
  width: 100%;
  padding: 10px;
  background: #f0eee9;
  display: flex;
}

.card {
  width: 100%;
  height: 100%;
  border-radius: 10px;
  background: white;
  display: flex;
  justify-content: center;
  flex-direction: column;
  padding: 15px 20px;
}

.card-title {
  font-size: 18px;
  height: 10%;
}

.shortcut {
  font-size: 16px;
  display: flex;
  color: grey;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}

.notice {
  height: 250px;
  margin-top: 20px;
  font-size: 16px;
  color: grey;
  overflow-y: auto;
}

.notice::-webkit-scrollbar {
  width: 3px;
}

.a {
  transition: 0.5s all;
}

.a:hover {
  color: black;
}

.html {
  max-height: 550px;
  overflow-y: auto;
}

.html::-webkit-scrollbar {
  width: 3px;
}
</style>

