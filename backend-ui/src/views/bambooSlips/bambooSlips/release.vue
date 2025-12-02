index.vue
<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="75px">
      <el-form-item label="簡號" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="請輸入簡號"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="品名" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="請輸入品名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="通稱" prop="generalCalledId">
        <el-select v-model="queryParams.generalCalledId" placeholder="請選擇通稱" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_general_called"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="遺址" prop="relics">
        <el-input
          v-model="queryParams.relics"
          placeholder="請輸入遺址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="時代" prop="easternEraId">
        <el-select v-model="queryParams.easternEraId" placeholder="請選擇時代" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_eastern_era"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="類型" prop="typeId">
        <el-select v-model="queryParams.typeId" placeholder="請選擇類型" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="形制" prop="formId">
        <el-select v-model="queryParams.formId" placeholder="請選擇形制" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_form"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="紋飾" prop="figureId">
        <el-select v-model="queryParams.figureId" placeholder="請選擇紋飾" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_figure"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="材質" prop="materialId">
        <el-select v-model="queryParams.materialId" placeholder="請選擇材質" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_material"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="字體" prop="fontId">
        <el-select v-model="queryParams.fontId" placeholder="請選擇字體" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_font"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="著錄" prop="record">
        <el-input
          v-model="queryParams.record"
          placeholder="請輸入著錄"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="單件/合編" prop="packageId">
        <el-select v-model="queryParams.packageId" placeholder="請選擇單件/合編" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_package"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="館藏地點" prop="collectionLocation">
        <el-input
          v-model="queryParams.collectionLocation"
          placeholder="請輸入館藏地點"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="狀態" prop="status">
        <el-select v-model="queryParams.status" placeholder="請選擇狀態" clearable>
          <el-option
            v-for="s in statusOptions"
            :key="s.status"
            :label="s.label"
            :value="s.status"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-check"
          size="mini"
          @click="handleBatchPublish"
          :disabled="multiple"
          v-hasPermi="['bambooSlips:bambooSlips:batchRelease']"
        >批量發布
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-close"
          size="mini"
          @click="handleBatchCancelPublish"
          :disabled="multiple"
          v-hasPermi="['bambooSlips:bambooSlips:batchCancelRelease']"
        >批量取消發布
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="bambooSlipsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="簡號" align="center" prop="code" fixed="left" sortable/>
      <!--      <el-table-column label="品名" align="center" prop="name" fixed="left" width="120" sortable/>-->
      <el-table-column label="通稱" align="center" prop="generalCalledId" width="120" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_general_called" :value="scope.row.generalCalledId"/>
        </template>
      </el-table-column>
      <el-table-column label="遺址" align="center" prop="relics" width="120" sortable/>
      <!--      <el-table-column label="時代" align="center" prop="easternEraId" width="120" sortable>-->
      <!--        <template slot-scope="scope">-->
      <!--          <dict-tag :options="dict.type.bamboo_slips_eastern_era" :value="scope.row.easternEraId"/>-->
      <!--          <span v-if="scope.row.westernEra">({{ scope.row.westernEra }})</span>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <!--      <el-table-column label="出土時間" align="center" prop="excavationTime" width="120"/>-->
      <el-table-column label="類型" align="center" prop="typeId" width="120" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_type" :value="scope.row.typeId"/>
        </template>
      </el-table-column>
      <el-table-column label="形制" align="center" prop="formId" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_form" :value="scope.row.formId"/>
        </template>
      </el-table-column>
      <el-table-column label="紋飾" align="center" prop="figureId" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_figure" :value="scope.row.figureId"/>
        </template>
      </el-table-column>
      <el-table-column label="材質" align="center" prop="materialId" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_material" :value="scope.row.materialId"/>
        </template>
      </el-table-column>
      <!--      <el-table-column label="字體" align="center" prop="fontId" sortable>-->
      <!--        <template slot-scope="scope">-->
      <!--          <dict-tag :options="dict.type.bamboo_slips_font" :value="scope.row.fontId"/>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <!--      <el-table-column label="經度" align="center" prop="longitude" width="120" sortable/>-->
      <!--      <el-table-column label="緯度" align="center" prop="latitude" width="120" sortable/>-->
      <!--      <el-table-column label="著錄" align="center" prop="record" width="120" sortable/>-->
      <!--      <el-table-column label="單件/合編" align="center" prop="packageId" sortable>-->
      <!--        <template slot-scope="scope">-->
      <!--          <dict-tag :options="dict.type.bamboo_slips_package" :value="scope.row.packageId" />-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <!--      <el-table-column label="館藏地點" align="center" prop="collectionLocation" width="120" sortable/>-->
      <!--      <el-table-column label="審核人" align="center" prop="auditBy" sortable/>-->
      <!--      <el-table-column label="審核時間" align="center" prop="auditTime" width="180" sortable/>-->
      <!--      <el-table-column label="錄入人" align="center" prop="createBy" sortable/>-->
      <!--      <el-table-column label="錄入時間" align="center" prop="createTime" width="180" sortable/>-->
      <el-table-column label="狀態" align="center" prop="status" fixed="right" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_audit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="260" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handlePublish(scope.row.id)"
            v-if="scope.row.status === 3"
            v-hasPermi="['bambooSlips:bambooSlips:release']"
          >發布
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelPublish(scope.row.id)"
            v-if="scope.row.status === 4"
            v-hasPermi="['bambooSlips:bambooSlips:releaseCancel']"
          >取消發布
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-s-flag"
            @click="handleMark(scope.row)"
            v-hasPermi="['bambooSlips:bambooSlips:mark']"
          >標注
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleInfo(scope.row.id)"
            v-hasPermi="['bambooSlips:bambooSlips:info']"
          >詳情
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <el-dialog title="簡牘信息詳情" :visible.sync="infoOpen" v-if="infoOpen" width="70%" append-to-body>
      <info :id="id" :dict="dict.type"/>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="infoOpen = false">確 定</el-button>
        <el-button @click="infoOpen = false">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="選擇標注的紅外線影像" :visible.sync="selectImgOpen" width="450px" append-to-body>
      <el-descriptions style="margin-top: 20px" :column="2" border direction="vertical"
                       :contentStyle="{'text-align': 'center'}"
                       :labelStyle="{'width': '120px', 'text-align': 'center'}">
        <el-descriptions-item v-for="item in markImages" :key="item.id" :label="item.name">
          <el-image
            class="markImageSelect"
            :src="item.url"
            @click="toMarkImage(item)"
            fit="cover"
            style="width: 100px; height: 100px"
          ></el-image>
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <el-dialog v-loading="markLoading" title="簡牘影像標注" :visible.sync="markOpen" width="90%" v-if="markOpen"
               append-to-body>
      <image-mark :image="markImage.url" :font-type="dict.type.character_pattern_font" :init-marks="marks" @getMarks="getMarks"/>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="handleAddCharacter">確 定</el-button>
        <el-button @click="markOpen = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listBambooSlips, submitAuditBambooSlips} from "@/api/bambooSlips/bambooSlips";
import Info from "@/views/bambooSlips/bambooSlips/info.vue";
import ImageMark from "@/components/ImageMark/index.vue";
import {batchAddCharacterPattern} from "@/api/characterPattern/characterPattern";
import {bambooSlipsImageMark, listBambooSlipsImage} from "@/api/bambooSlips/bambooSlipsImage";

export default {
  name: "BambooSlipsAudit",
  components: {ImageMark, Info},
  dicts: ['bamboo_slips_form', 'bamboo_slips_type', 'bamboo_slips_general_called', 'bamboo_slips_relics', 'bamboo_slips_eastern_era', 'sys_audit_status', 'bamboo_slips_figure', 'bamboo_slips_font', 'bamboo_slips_material', 'bamboo_slips_package', 'bamboo_slips_image_type', 'bamboo_slips_image_direction'],
  data() {
    return {
      markLoading: false,
      marks: [],
      selectImgOpen: false,
      markImage: {},
      markOpen: false,
      markImages: [],
      // 遮罩層
      loading: true,
      // 選中數組
      id: null,
      ids: [],
      selectDatas: [],
      // 非單個禁用
      single: true,
      // 非多個禁用
      multiple: true,
      // 显示搜索條件
      showSearch: false,
      // 總條數
      total: 0,
      // 簡牘信息錄入表格數據
      bambooSlipsList: [],
      infoOpen: false,
      // 發布時間時間範圍
      daterangeAuditTime: [],
      // 發布時間時間範圍
      daterangeReleaseTime: [],
      statusOptions: [
        {
          status: 3,
          label: "未發佈"
        },
        {
          status: 4,
          label: "已發佈"
        }
      ],
      // 查詢參數
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null,
        annotation: null,
        generalCalledId: null,
        relicsId: null,
        easternEraId: null,
        westernEra: null,
        typeId: null,
        formId: null,
        figureId: null,
        materialId: null,
        fontId: null,
        record: null,
        packageId: null,
        associationCode: null,
        collectionLocation: null,
        relicesId: null,
        statusScope: "3,4",
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        createBy: null,
        createTime: null,
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查詢簡牘信息錄入列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeAuditTime && '' != this.daterangeAuditTime) {
        this.queryParams.params["beginAuditTime"] = this.daterangeAuditTime[0];
        this.queryParams.params["endAuditTime"] = this.daterangeAuditTime[1];
      }
      if (null != this.daterangeReleaseTime && '' != this.daterangeReleaseTime) {
        this.queryParams.params["beginReleaseTime"] = this.daterangeReleaseTime[0];
        this.queryParams.params["endReleaseTime"] = this.daterangeReleaseTime[1];
      }
      listBambooSlips(this.queryParams).then(response => {
        this.bambooSlipsList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按鈕 test
    cancel() {
      this.open = false;
      this.uploadOpen = false;
      this.reset();
    },
    // 表單重置
    reset() {
      this.form = {
        id: null,
        code: null,
        name: null,
        annotation: null,
        generalCalledId: null,
        relicsId: null,
        easternEraId: null,
        westernEra: null,
        typeId: null,
        formId: null,
        figureId: null,
        materialId: null,
        fontId: null,
        annotationProofreading: null,
        length: null,
        width: null,
        thickness: null,
        path: null,
        weight: null,
        record: null,
        packageId: null,
        associationCode: null,
        collectionLocation: null,
        relicesId: null,
        status: null,
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    /** 搜索按鈕操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按鈕操作 */
    resetQuery() {
      this.daterangeAuditTime = [];
      this.daterangeReleaseTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多選框選中數據
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.selectDatas = selection
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleBatchPublish() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 3) {
            this.$message({
              message: '已審核狀態的簡牘信息方可發布',
              type: 'error'
            })
            throw new Error('已審核狀態的簡牘信息方可發布')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否發布此' + this.ids.length + '條簡牘信息？').then(() => {
        submitAuditBambooSlips(this.ids.toString(), 4).then(res => {
          this.getList();
          this.$modal.msgSuccess("發布成功");
        })
      })
    },
    handleBatchCancelPublish() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 4) {
            this.$message({
              message: '已發布狀態的簡牘信息方可取消發布',
              type: 'error'
            })
            throw new Error('已發布狀態的簡牘信息方可取消發布')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否取消發布此' + this.ids.length + '條簡牘信息？').then(() => {
        submitAuditBambooSlips(this.ids.toString(), 3).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消發布成功");
        })
      })
    },
    handlePublish(id) {
      this.$modal.confirm('確認發布此簡牘信息？').then(() => {
        submitAuditBambooSlips(id, 4).then(res => {
          this.infoOpen = false
          this.getList();
          this.$modal.msgSuccess("發布成功");
        })
      })
    },
    handleCancelPublish(id) {
      this.$modal.confirm('是否將此簡牘信息取消發布？').then(() => {
        submitAuditBambooSlips(id, 3).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消發布成功");
        })
      })
    },
    handleInfo(id) {
      this.id = id
      this.infoOpen = true
    },
    handleMark(row) {
      this.markBambooSlipsInfo = row;
      this.markImages = []
      listBambooSlipsImage({
        bambooSlipsId: row.id, type: 1
      }).then(res => {
        if (res.rows.length !== 0) {
          res.rows.forEach(r => {
            r.url = process.env.VUE_APP_BASE_API + r.url
          })
          this.markImages = res.rows
          this.selectImgOpen = true
        } else {
          this.$message({
            message: "該簡牘無紅外線照片影像，請上傳后再進行標注",
            type: 'error'
          })
        }
      })
    },
    toMarkImage(item) {
      this.markImage = {
        id: item.id,
        url: item.url
      }
      bambooSlipsImageMark(item.id).then(res => {
        this.marks = res.data
        this.selectImgOpen = false
        this.markOpen = true
      })
    },
    getMarks(e) {
      this.marks = e
    },
    handleAddCharacter() {
      this.markLoading = true
      try {
        this.marks.forEach(mark => {
          mark.markImgId = this.markImage.id
          mark.associationCode = this.markBambooSlipsInfo.code
          if (!mark.image || !mark.chineseCharacter || !mark.annotation) {
            this.$message({
              message: "請完善所有信息后提交"
            })
            throw new Error()
          }
        })
      } catch (e) {
        this.markLoading = false
        return
      }
      batchAddCharacterPattern({
        list: this.marks
      }).then(res => {
        this.markLoading = false
        this.$message({
          message: "字形標注操作成功",
          type: 'success'
        })
        this.markOpen = false
      })
    },
  }
};
</script>
