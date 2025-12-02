<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="100px">
      <el-form-item label="書名" prop="bookName">
        <el-input
          v-model="queryParams.bookName"
          placeholder="請輸入書名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="叢書名" prop="seriesBookName">
        <el-input
          v-model="queryParams.seriesBookName"
          placeholder="請輸入叢書名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="ISBN" prop="isbn">
        <el-input
          v-model="queryParams.isbn"
          placeholder="ISBN"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="作者" prop="author">
        <el-input
          v-model="queryParams.author"
          placeholder="請輸入作者"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="出版社" prop="publishingHouse">
        <el-input
          v-model="queryParams.publishingHouse"
          placeholder="請輸入出版社"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="版次">
        <el-date-picker
          v-model="daterangePublishingDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="開始日期"
          end-placeholder="結束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="簡牘通稱" prop="categoryId">
        <el-select v-model="queryParams.generalCalledId" placeholder="請選擇簡牘通稱" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_general_called"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="分類" prop="categoryId">
        <el-select v-model="queryParams.categoryId" placeholder="請選擇分類" clearable>
          <el-option
            v-for="dict in dict.type.electronic_record_category"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="主題詞" prop="themeWord">
        <el-input
          v-model="queryParams.themeWord"
          placeholder="請輸入主題詞"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="中圖分類號" prop="classifyNumber">
        <el-input
          v-model="queryParams.classifyNumber"
          placeholder="請輸入中圖分類號"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="學科編號" prop="subjectCode">
        <el-input
          v-model="queryParams.subjectCode"
          placeholder="請輸入學科編號"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="狀態" prop="status">
        <el-select v-model="queryParams.status" placeholder="請選擇狀態" clearable>
          <el-option
            v-for="dict in dict.type.sys_audit_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="審核人" prop="auditBy">
        <el-input
          v-model="queryParams.auditBy"
          placeholder="請輸入審核人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="審核時間">
        <el-date-picker
          v-model="daterangeAuditTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="開始日期"
          end-placeholder="結束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="發布人" prop="releaseBy">
        <el-input
          v-model="queryParams.releaseBy"
          placeholder="請輸入發布人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="發布時間">
        <el-date-picker
          v-model="daterangeReleaseTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="開始日期"
          end-placeholder="結束日期"
        ></el-date-picker>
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
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['electronicRecordInfo:electronicRecordInfo:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-upload2"
          size="mini"
          @click="modalData.open = true"
          v-hasPermi="['electronicRecordInfo:electronicRecordInfo:batchAdd']"
        >批量信息導入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-check"
          size="mini"
          @click="handleBatchSubmit"
          :disabled="multiple"
          v-hasPermi="['electronicRecordInfo:electronicRecordInfo:batchSubmit']"
        >批量提交
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-close"
          size="mini"
          @click="handleBatchCancelSubmit"
          :disabled="multiple"
          v-hasPermi="['electronicRecordInfo:electronicRecordInfo:batchCancelSubmit']"
        >批量取消提交
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="electronicRecordInfoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="書名" align="center" prop="bookName" fixed="left" width="180" sortable/>
      <el-table-column label="叢書名" align="center" prop="seriesBookName" width="180" sortable/>
      <el-table-column label="ISBN" align="center" prop="isbn" width="180" sortable/>
      <el-table-column label="作者" align="center" prop="author" width="100" sortable/>
      <el-table-column label="出版社" align="center" prop="publishingHouse" width="180" sortable/>
      <el-table-column label="版次" align="center" prop="publishingDate" width="120" sortable>
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.publishingDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="頁碼" align="center" prop="pagination" sortable/>
      <el-table-column label="簡牘通稱" align="center" prop="categoryId" width="120" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_general_called" :value="scope.row.generalCalledId"/>
        </template>
      </el-table-column>
      <el-table-column label="分類" align="center" prop="categoryId" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.electronic_record_category" :value="scope.row.categoryId"/>
        </template>
      </el-table-column>
      <el-table-column label="主題詞" align="center" prop="themeWord" width="120" sortable/>
      <el-table-column label="中圖分類號" align="center" prop="classifyNumber" width="120" sortable/>
      <el-table-column label="學科編號" align="center" prop="subjectCode" width="120" sortable/>
      <el-table-column label="封面" align="center" prop="coverImage" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.coverImage" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="电子版" align="center" prop="electronicVersion" width="150">
        <template slot-scope="scope">
          <el-tooltip class="item" effect="dark" :content="scope.row.electronicVersion" placement="top">
            <el-link type="primary" :href="filePrefix + scope.row.electronicVersion" target="_blank">點擊下載电子版
            </el-link>
          </el-tooltip>
        </template>
      </el-table-column>
      <!--      <el-table-column label="審核人" align="center" prop="auditBy" sortable/>-->
      <!--      <el-table-column label="審核時間" align="center" prop="auditTime" width="180" sortable>-->
      <!--        <template slot-scope="scope">-->
      <!--          <span>{{ parseTime(scope.row.auditTime, '{y}-{m}-{d}') }}</span>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <!--      <el-table-column label="錄入人" align="center" prop="createBy" sortable/>-->
      <!--      <el-table-column label="錄入時間" align="center" prop="createTime" width="180" sortable/>-->
      <el-table-column label="狀態" align="center" prop="status" fixed="right" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_audit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding" fixed="right" width="220px">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['electronicRecordInfo:electronicRecordInfo:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['electronicRecordInfo:electronicRecordInfo:remove']"
          >刪除
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleSubmit(scope.row.id)"
            v-if="scope.row.status === 1"
            v-hasPermi="['electronicRecordInfo:electronicRecordInfo:submit']"
          >提交
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelSubmit(scope.row.id)"
            v-if="scope.row.status === 2"
            v-hasPermi="['electronicRecordInfo:electronicRecordInfo:submitCancel']"
          >取消提交
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleInfo(scope.row.id)"
            v-hasPermi="['electronicRecordInfo:electronicRecordInfo:info']"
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

    <export-excel-modal
      :options='modalData'
      @getList="getList"
    />

    <!-- 添加或修改电子著作信息錄入對話框 -->
    <el-dialog :title="title" :visible.sync="open" :close-on-click-modal="false" :close-on-press-escape="false"
               width="50%" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-form-item label="書名" prop="bookName">
          <el-input v-model="form.bookName" placeholder="請輸入書名"/>
        </el-form-item>
        <el-form-item label="叢書名" prop="seriesBookName">
          <el-input v-model="form.seriesBookName" placeholder="請輸入叢書名"/>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="ISBN" prop="isbn">
              <el-input v-model="form.isbn" placeholder="請輸入ISBN"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作者" prop="author">
              <el-input v-model="form.author" placeholder="請輸入作者"/>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row>
          <el-col :span="12">
            <el-form-item label="出版社" prop="publishingHouse">
              <el-input v-model="form.publishingHouse" placeholder="請輸入出版社"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="版次" prop="publishingDate">
              <el-input v-model="form.publishingDate" placeholder="請輸入版次"/>
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="簡牘通稱" prop="generalCalledId">
              <el-select v-model="form.generalCalledId" placeholder="請選擇簡牘通稱" style="width: 100%" clearable>
                <el-option
                  v-for="dict in dict.type.bamboo_slips_general_called"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="分類" prop="categoryId">
              <el-select v-model="form.categoryId" placeholder="請選擇分類" style="width: 100%">
                <el-option
                  v-for="dict in dict.type.electronic_record_category"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="頁碼" prop="pagination">
          <el-input v-model="form.pagination" placeholder="請輸入頁碼"/>
        </el-form-item>
        <el-form-item label="主題詞" prop="themeWord">
          <el-input v-model="form.themeWord" placeholder="請輸入主題詞"/>
        </el-form-item>
        <el-form-item label="中圖分類號" prop="classifyNumber">
          <el-input v-model="form.classifyNumber" placeholder="請輸入中圖分類號"/>
        </el-form-item>
        <el-form-item label="學科編號" prop="subjectCode">
          <el-input v-model="form.subjectCode" placeholder="請輸入學科編號"/>
        </el-form-item>
        <el-form-item label="摘要" prop="excerpt">
          <el-input type="textarea" v-model="form.excerpt" placeholder="請輸入摘要"/>
        </el-form-item>
        <el-form-item label="封面" prop="coverImage">
          <image-upload v-model="form.coverImage" :limit="1"/>
        </el-form-item>
        <el-form-item label="* 是否提供下载" prop="downloadFlag">
          <el-switch
            v-model="form.downloadFlag" active-value="1" inactive-value="0"/>
        </el-form-item>
        <el-form-item label="* 电子版" prop="electronicVersion" v-show="form.downloadFlag === '1'">
          <file-split-upload :file="form.electronicVersion" @getFile="getElectronicVersion"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">確 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="電子著作信息詳情" :visible.sync="infoOpen" v-if="infoOpen" width="70%" append-to-body>
      <info :id="id" :dict="dict.type"/>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="infoOpen = false">確 定</el-button>
        <el-button @click="infoOpen = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addElectronicRecordInfo,
  delElectronicRecordInfo,
  getElectronicRecordInfo,
  listElectronicRecordInfo,
  submitAudit,
  updateElectronicRecordInfo
} from "@/api/electronicRecordInfo/electronicRecordInfo";
import Info from "@/views/electronicRecordInfo/electronicRecordInfo/info.vue";
import ExportExcelModal from "@/components/ImportExcel/index.vue";
import {downloadFileByName} from "@/api/system/file";
import FileSplitUpload from "@/components/FileSplitUpload/index.vue";

export default {
  name: "ElectronicRecordInfo",
  components: {FileSplitUpload, ExportExcelModal, Info},
  dicts: ['electronic_record_category', 'sys_audit_status', 'bamboo_slips_general_called'],
  data() {
    return {
      filePrefix: process.env.VUE_APP_BASE_API,
      modalData: {
        title: '批量信息導入',
        open: false,
        templateUrl: 'electronicRecordInfo/electronicRecordInfo/importExcelTemplate',
        checkUrl: 'electronicRecordInfo/electronicRecordInfo/checkBatchData',
        insertUrl: 'electronicRecordInfo/electronicRecordInfo'
      },
      infoOpen: false,
      // 遮罩層
      loading: true,
      // 選中數組
      ids: [],
      // 非單個禁用
      single: true,
      // 非多個禁用
      multiple: true,
      // 显示搜索條件
      showSearch: false,
      // 總條數
      total: 0,
      // 电子著作信息錄入表格數據
      electronicRecordInfoList: [],
      // 彈出層標題
      title: "",
      // 是否显示彈出層
      open: false,
      // 發布時間時間範圍
      daterangePublishingDate: [],
      // 發布時間時間範圍
      daterangeAuditTime: [],
      // 發布時間時間範圍
      daterangeReleaseTime: [],
      // 查詢參數
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        bookName: null,
        seriesBookName: null,
        isbn: null,
        author: null,
        publishingHouse: null,
        publishingDate: null,
        categoryId: null,
        themeWord: null,
        classifyNumber: null,
        subjectCode: null,
        status: null,
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        statusScope: "1,2",
      },
      // 表單參數
      form: {},
      selectDatas: [],
      // 表單校驗
      rules: {
        bookName: [
          {required: true, message: "書名不能為空", trigger: "blur"}
        ],
        isbn: [
          {required: true, message: "isbn不能為空", trigger: "blur"}
        ],
        author: [
          {required: true, message: "作者不能為空", trigger: "blur"}
        ],
        publishingHouse: [
          {required: true, message: "出版社不能為空", trigger: "blur"}
        ],
        publishingDate: [
          {required: true, message: "版次不能為空", trigger: "blur"}
        ],
        pagination: [
          {required: true, message: "頁碼不能為空", trigger: "blur"}
        ],
        categoryId: [
          {required: true, message: "分類不能為空", trigger: "change"}
        ],
        coverImage: [
          {required: true, message: "封面不能為空", trigger: "blur"}
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    downloadFile(file) {
      downloadFileByName(file).then(res => {
        let url = window.URL.createObjectURL(new Blob([res]))
        let link = document.createElement('a')
        link.style.display = 'none';
        link.href = url;
        link.setAttribute('download', file);
        document.body.appendChild(link);
        link.click();
      })
    },
    /** 查詢电子著作信息錄入列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangePublishingDate && '' != this.daterangePublishingDate) {
        this.queryParams.params["beginPublishingDate"] = this.daterangePublishingDate[0];
        this.queryParams.params["endPublishingDate"] = this.daterangePublishingDate[1];
      }
      if (null != this.daterangeAuditTime && '' != this.daterangeAuditTime) {
        this.queryParams.params["beginAuditTime"] = this.daterangeAuditTime[0];
        this.queryParams.params["endAuditTime"] = this.daterangeAuditTime[1];
      }
      if (null != this.daterangeReleaseTime && '' != this.daterangeReleaseTime) {
        this.queryParams.params["beginReleaseTime"] = this.daterangeReleaseTime[0];
        this.queryParams.params["endReleaseTime"] = this.daterangeReleaseTime[1];
      }
      listElectronicRecordInfo(this.queryParams).then(response => {
        this.electronicRecordInfoList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按鈕
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表單重置
    reset() {
      this.form = {
        id: null,
        bookName: null,
        seriesBookName: null,
        isbn: null,
        author: null,
        publishingHouse: null,
        publishingDate: null,
        pagination: null,
        categoryId: null,
        themeWord: null,
        classifyNumber: null,
        subjectCode: null,
        excerpt: null,
        coverImage: null,
        downloadFlag: '0',
        electronicVersion: null,
        status: null,
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        statusScope: "1,2",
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
      this.daterangePublishingDate = [];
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
    /** 新增按鈕操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "电子著作信息錄入";
    },
    /** 修改按鈕操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getElectronicRecordInfo(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改电子著作信息";
      });
    },
    /** 提交按鈕 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.downloadFlag === '1') {
            if (!this.form.electronicVersion) {
              this.$modal.msgError("允許下載時需上傳電子版");
              return
            }
          }
          if (this.form.id != null) {
            updateElectronicRecordInfo(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addElectronicRecordInfo(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 刪除按鈕操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否確認刪除电子著作信息錄入編號為"' + ids + '"的數據項？').then(function () {
        return delElectronicRecordInfo(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("刪除成功");
      }).catch(() => {
      });
    },
    handleInfo(id) {
      this.id = id
      this.infoOpen = true
    },
    handleBatchSubmit() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 1) {
            this.$message({
              message: '已保存狀態的電子著作信息方可提交審核',
              type: 'error'
            })
            throw new Error('已保存狀態的電子著作信息方可提交審核')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否將' + this.ids.length + '條電子著作信息提交審核？').then(() => {
        submitAudit(this.ids.toString(), 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("提交成功");
        })
      })
    },
    handleBatchCancelSubmit() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 2) {
            this.$message({
              message: '待審核狀態的電子著作信息方可取消提交',
              type: 'error'
            })
            throw new Error('待審核狀態的電子著作信息方可取消提交')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否取消提交此' + this.ids.length + '條電子著作信息？').then(() => {
        submitAudit(this.ids.toString(), 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    },
    handleSubmit(id) {
      this.$modal.confirm('是否將此電子著作信息提交審核？').then(() => {
        submitAudit(id, 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("提交成功");
        })
      })
    },
    handleCancelSubmit(id) {
      this.$modal.confirm('是否將此電子著作信息取消提交審核？').then(() => {
        submitAudit(id, 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    },
    getElectronicVersion(e) {
      this.form.electronicVersion = e;
    }
  }
};
</script>
