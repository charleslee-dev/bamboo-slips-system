<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="題名" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="請輸入題名"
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
      <el-form-item label="作者單位" prop="authorUnit">
        <el-input
          v-model="queryParams.authorUnit"
          placeholder="請輸入作者單位"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="來源" prop="source">
        <el-input
          v-model="queryParams.source"
          placeholder="請輸入來源"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="發表時間">
        <el-date-picker
          v-model="daterangePublishDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="開始日期"
          end-placeholder="結束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="摘要" prop="excerpt">
        <el-input
          v-model="queryParams.excerpt"
          placeholder="請輸入摘要"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="關鍵詞" prop="keyWord">
        <el-input
          v-model="queryParams.keyWord"
          placeholder="請輸入關鍵詞"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="基金資助" prop="funded">
        <el-input
          v-model="queryParams.funded"
          placeholder="請輸入基金資助"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="主題" prop="topic">
        <el-input
          v-model="queryParams.topic"
          placeholder="請輸入主題"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="專輯" prop="album">
        <el-input
          v-model="queryParams.album"
          placeholder="請輸入專輯"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="專題" prop="specialTopic">
        <el-input
          v-model="queryParams.specialTopic"
          placeholder="請輸入專題"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="頁碼" prop="pagination">
        <el-input
          v-model="queryParams.pagination"
          placeholder="請輸入頁碼"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="頁數" prop="pageSize">
        <el-input
          v-model="queryParams.pageSize"
          placeholder="請輸入頁數"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="分類號" prop="categoryNumber">
        <el-input
          v-model="queryParams.categoryNumber"
          placeholder="請輸入分類號"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="大小" prop="size">
        <el-input
          v-model="queryParams.size"
          placeholder="請輸入大小"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="文獻類別" prop="typeId">
        <el-select v-model="queryParams.typeId" placeholder="請選擇文獻類別" clearable>
          <el-option
            v-for="dict in dict.type.literature_resource_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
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
          v-hasPermi="['characterPattern:characterPattern:add']"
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
          v-hasPermi="['characterPattern:characterPattern:batchAdd']"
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
          v-hasPermi="['characterPattern:characterPattern:batchSubmit']"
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
          v-hasPermi="['characterPattern:characterPattern:batchCancelSubmit']"
        >批量取消提交
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="literatureResourceList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="題名" align="center" prop="name" width="180" fixed="left" sortable/>
      <el-table-column label="作者" align="center" prop="author" width="180" sortable/>
      <el-table-column label="作者單位" align="center" prop="authorUnit" width="240" sortable/>
      <el-table-column label="來源" align="center" prop="source" width="180" sortable/>
      <el-table-column label="發表時間" align="center" prop="publishDate" width="180" sortable>
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.publishDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="關鍵詞" align="center" prop="keyWord" width="240" sortable/>
      <el-table-column label="基金資助" align="center" prop="funded" width="380" sortable/>
      <el-table-column label="主題" align="center" prop="topic" width="200" sortable/>
      <el-table-column label="專輯" align="center" prop="album" width="240" sortable/>
      <el-table-column label="專題" align="center" prop="specialTopic" width="120" sortable/>
      <el-table-column label="頁碼" align="center" prop="pagination" width="120" sortable/>
      <el-table-column label="頁數" align="center" prop="pageSize" width="120" sortable/>
      <el-table-column label="分類號" align="center" prop="categoryNumber" width="120" sortable/>
      <el-table-column label="大小" align="center" prop="size" width="120" sortable/>
      <el-table-column label="文獻類別" align="center" prop="typeId" width="120" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.literature_resource_type" :value="scope.row.typeId"/>
        </template>
      </el-table-column>
      <el-table-column label="附件" align="center" prop="annex" width="150">
        <template slot-scope="scope">
          <el-tooltip class="item" effect="dark" :content="scope.row.annex" placement="top">
            <el-link type="primary" :href="filePrefix + scope.row.annex" target="_blank">點擊下載附件</el-link>
          </el-tooltip>
        </template>
      </el-table-column>
      <el-table-column label="是否投稿" align="center" prop="annex" width="150">
        <template slot-scope="scope">
          {{scope.row.contributeFlag === '0' ? '否':'是'}}
        </template>
      </el-table-column>
      <el-table-column label="投稿人" align="center" prop="contributeByName" width="120" />
<!--      <el-table-column label="審核人" align="center" prop="auditBy" width="120" sortable/>-->
<!--      <el-table-column label="審核時間" align="center" prop="auditTime" width="180" sortable>-->
<!--        <template slot-scope="scope">-->
<!--          <span>{{ parseTime(scope.row.auditTime, '{y}-{m}-{d}') }}</span>-->
<!--        </template>-->
<!--      </el-table-column>-->
<!--      <el-table-column label="發布人" align="center" prop="releaseBy" width="120" sortable/>-->
<!--      <el-table-column label="發布時間" align="center" prop="releaseTime" width="180" sortable>-->
<!--        <template slot-scope="scope">-->
<!--          <span>{{ parseTime(scope.row.releaseTime, '{y}-{m}-{d}') }}</span>-->
<!--        </template>-->
<!--      </el-table-column>-->
      <el-table-column label="狀態" align="center" prop="status" fixed="right" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_audit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="280" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['literatureResource:literatureResource:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['literatureResource:literatureResource:remove']"
          >刪除
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleSubmit(scope.row.id)"
            v-if="scope.row.status === 1"
            v-hasPermi="['literatureResource:literatureResource:submit']"
          >提交
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelSubmit(scope.row.id)"
            v-if="scope.row.status === 2"
            v-hasPermi="['literatureResource:literatureResource:submitCancel']"
          >取消提交
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleInfo(scope.row.id)"
            v-hasPermi="['literatureResource:literatureResource:info']"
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

    <!-- 添加或修改文獻資源對話框 -->
    <el-dialog :title="title" :visible.sync="open" :close-on-click-modal="false" :close-on-press-escape="false" width="50%" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="題名" prop="name">
          <el-input v-model="form.name" placeholder="請輸入題名"/>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="作者" prop="author">
              <el-input v-model="form.author" placeholder="請輸入作者"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作者單位" prop="authorUnit">
              <el-input v-model="form.authorUnit" placeholder="請輸入作者單位"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="來源" prop="source">
              <el-input v-model="form.source" placeholder="請輸入來源"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="發表時間" prop="publishDate">
              <el-date-picker clearable
                              v-model="form.publishDate"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="請選擇發表時間" style="width: 100%">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="摘要" prop="excerpt">
          <el-input type="textarea" v-model="form.excerpt" placeholder="請輸入摘要"/>
        </el-form-item>
        <el-form-item label="關鍵詞" prop="keyWord">
          <el-input v-model="form.keyWord" placeholder="請輸入關鍵詞"/>
        </el-form-item>
        <el-form-item label="基金資助" prop="funded">
          <el-input v-model="form.funded" placeholder="請輸入基金資助"/>
        </el-form-item>
        <el-form-item label="主題" prop="topic">
          <el-input v-model="form.topic" placeholder="請輸入主題"/>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="專輯" prop="album">
              <el-input v-model="form.album" placeholder="請輸入專輯"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="專題" prop="specialTopic">
              <el-input v-model="form.specialTopic" placeholder="請輸入專題"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="頁碼" prop="pagination">
              <el-input v-model="form.pagination" placeholder="請輸入頁碼"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="頁數" prop="pageSize">
              <el-input v-model="form.pageSize" placeholder="請輸入頁數"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="分類號" prop="categoryNumber">
              <el-input v-model="form.categoryNumber" placeholder="請輸入分類號"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="大小" prop="size">
              <el-input v-model="form.size" placeholder="請輸入大小"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="文獻類別" prop="typeId">
          <el-select v-model="form.typeId" placeholder="請選擇文獻類別" style="width: 100%;" @change="typeChange">
            <el-option
              v-for="dict in dict.type.literature_resource_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <div v-if="form.typeId">
          <el-row>
            <el-col :span="12">
              <el-form-item :label="additionalFields[0]" prop="additionalFields1">
                <el-input v-model="form.additionalFields1" :placeholder="`請輸入${additionalFields[0]}`"/>
              </el-form-item>
            </el-col>
            <el-col :span="12">
              <el-form-item :label="additionalFields[1]" prop="additionalFields2">
                <el-input v-model="form.additionalFields2" :placeholder="`請輸入${additionalFields[1]}`"/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-form-item :label="additionalFields[2]" prop="additionalFields3">
            <el-input v-model="form.additionalFields3" :placeholder="`請輸入${additionalFields[2]}`"/>
          </el-form-item>
        </div>
        <el-form-item label="原文附件" prop="annex">
          <file-split-upload @getFile="getAnnex"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">確 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="文獻資源詳情" :visible.sync="infoOpen" v-if="infoOpen" width="70%" append-to-body>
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
  addLiteratureResource,
  delLiteratureResource,
  getLiteratureResource,
  listLiteratureResource,
  submitAudit,
  updateLiteratureResource
} from "@/api/literatureResource/literatureResource";
import ExportExcelModal from "@/components/ImportExcel/index.vue";
import Info from "@/views/literatureResource/literatureResource/info.vue";
import {downloadFile} from "@/api/system/file";
import FileSplitUpload from "@/components/FileSplitUpload/index.vue";

export default {
  name: "LiteratureResource",
  components: {FileSplitUpload, Info, ExportExcelModal},
  dicts: ['literature_resource_type', 'sys_audit_status'],
  data() {
    return {
      filePrefix: process.env.VUE_APP_BASE_API,
      id: null,
      infoOpen: false,
      modalData: {
        title: '批量信息導入',
        open: false,
        templateUrl: 'literatureResource/literatureResource/importExcelTemplate',
        checkUrl: 'literatureResource/literatureResource/checkBatchData',
        insertUrl: 'literatureResource/literatureResource'
      },
      additionalFields: [],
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
      // 文獻資源表格數據
      literatureResourceList: [],
      // 彈出層標題
      title: "",
      // 是否显示彈出層
      open: false,
      // 附加字段3時間範圍
      daterangePublishDate: [],
      // 附加字段3時間範圍
      daterangeAuditTime: [],
      // 附加字段3時間範圍
      daterangeReleaseTime: [],
      // 查詢參數
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        author: null,
        authorUnit: null,
        source: null,
        publishDate: null,
        excerpt: null,
        keyWord: null,
        funded: null,
        topic: null,
        album: null,
        specialTopic: null,
        pagination: null,
        pageNumber: null,
        categoryNumber: null,
        size: null,
        typeId: null,
        annex: null,
        status: null,
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        statusScope: "1,2",
      },
      // 表單參數
      form: {},
      // 表單校驗
      rules: {
        name: [
          {required: true, message: "題名不能為空", trigger: "blur"}
        ],
        source: [
          {required: true, message: "來源不能為空", trigger: "blur"}
        ],
        publishDate: [
          {required: true, message: "發表時間不能為空", trigger: "blur"}
        ],
        excerpt: [
          {required: true, message: "摘要不能為空", trigger: "blur"}
        ],
        keyWord: [
          {required: true, message: "關鍵詞不能為空", trigger: "blur"}
        ],
        categoryNumber: [
          {required: true, message: "分類號不能為空", trigger: "blur"}
        ],
        typeId: [
          {required: true, message: "文獻類別不能為空", trigger: "change"}
        ],
        annex: [
          {required: true, message: "附件不能為空", trigger: "blur"}
        ],
        status: [
          {required: true, message: "狀態不能為空", trigger: "change"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    downloadFile,
    /** 查詢文獻資源列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangePublishDate && '' != this.daterangePublishDate) {
        this.queryParams.params["beginPublishDate"] = this.daterangePublishDate[0];
        this.queryParams.params["endPublishDate"] = this.daterangePublishDate[1];
      }
      if (null != this.daterangeAuditTime && '' != this.daterangeAuditTime) {
        this.queryParams.params["beginAuditTime"] = this.daterangeAuditTime[0];
        this.queryParams.params["endAuditTime"] = this.daterangeAuditTime[1];
      }
      if (null != this.daterangeReleaseTime && '' != this.daterangeReleaseTime) {
        this.queryParams.params["beginReleaseTime"] = this.daterangeReleaseTime[0];
        this.queryParams.params["endReleaseTime"] = this.daterangeReleaseTime[1];
      }
      listLiteratureResource(this.queryParams).then(response => {
        this.literatureResourceList = response.rows;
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
        name: null,
        author: null,
        authorUnit: null,
        source: null,
        publishDate: null,
        excerpt: null,
        keyWord: null,
        funded: null,
        topic: null,
        album: null,
        specialTopic: null,
        pagination: null,
        pageSize: null,
        categoryNumber: null,
        size: null,
        typeId: null,
        annex: null,
        additionalFields1: null,
        additionalFields2: null,
        additionalFields3: null,
        status: null,
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        statusScope: "1,2",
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
      this.daterangePublishDate = [];
      this.daterangeAuditTime = [];
      this.daterangeReleaseTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多選框選中數據
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按鈕操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "文獻資源錄入";
    },
    /** 修改按鈕操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getLiteratureResource(id).then(response => {
        this.typeChange(row.typeId)
        this.form = response.data;
        this.open = true;
        this.title = "修改文獻資源";
      });
    },
    /** 提交按鈕 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateLiteratureResource(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addLiteratureResource(this.form).then(response => {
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
      this.$modal.confirm('是否確認刪除文獻資源編號為"' + ids + '"的數據項？').then(function () {
        return delLiteratureResource(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("刪除成功");
      }).catch(() => {
      });
    },
    typeChange(e) {
      e = e - 1
      const dicts = this.dict.type.literature_resource_type
      for (const dict in dicts) {
        if (e === parseInt(dict)) {
          console.log("匹配了")
          this.additionalFields = dicts[dict].raw.remark.split(";")
          break
        }
      }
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
              message: '已保存狀態的文獻資源方可提交審核',
              type: 'error'
            })
            throw new Error('已保存狀態的文獻資源方可提交審核')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否將' + this.ids.length + '條文獻資源提交審核？').then(() => {
        submitAudit(this.ids.toString(), 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("提交成功");
        })
      })
    },
    handleBatchCancelSubmit(){
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 2) {
            this.$message({
              message: '待審核狀態的文獻資源方可取消提交',
              type: 'error'
            })
            throw new Error('待審核狀態的文獻資源方可取消提交')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否取消提交此' + this.ids.length + '條文獻資源？').then(() => {
        submitAudit(this.ids.toString(), 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    },
    handleSubmit(id) {
      this.$modal.confirm('是否將此文獻資源提交審核？').then(() => {
        submitAudit(id, 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("提交成功");
        })
      })
    },
    handleCancelSubmit(id) {
      this.$modal.confirm('是否將此文獻資源取消提交審核？').then(() => {
        submitAudit(id, 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    },
    getAnnex(e) {
      this.form.annex = e
    }
  }
};
</script>
