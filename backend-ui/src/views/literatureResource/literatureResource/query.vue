<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="题名" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="請輸入题名"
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
      <el-form-item label="作者单位" prop="authorUnit">
        <el-input
          v-model="queryParams.authorUnit"
          placeholder="請輸入作者单位"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="来源" prop="source">
        <el-input
          v-model="queryParams.source"
          placeholder="請輸入来源"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发表时间">
        <el-date-picker
          v-model="daterangePublishDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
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
      <el-form-item label="关键词" prop="keyWord">
        <el-input
          v-model="queryParams.keyWord"
          placeholder="請輸入关键词"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="基金资助" prop="funded">
        <el-input
          v-model="queryParams.funded"
          placeholder="請輸入基金资助"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="主题" prop="topic">
        <el-input
          v-model="queryParams.topic"
          placeholder="請輸入主题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="专辑" prop="album">
        <el-input
          v-model="queryParams.album"
          placeholder="請輸入专辑"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="专题" prop="specialTopic">
        <el-input
          v-model="queryParams.specialTopic"
          placeholder="請輸入专题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="页码" prop="pagination">
        <el-input
          v-model="queryParams.pagination"
          placeholder="請輸入页码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="页数" prop="pageNumber">
        <el-input
          v-model="queryParams.pageNumber"
          placeholder="請輸入页数"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="分类号" prop="categoryNumber">
        <el-input
          v-model="queryParams.categoryNumber"
          placeholder="請輸入分类号"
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
      <el-form-item label="文献类别" prop="typeId">
        <el-select v-model="queryParams.typeId" placeholder="请选择文献类别" clearable>
          <el-option
            v-for="dict in dict.type.literature_resource_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option
            v-for="dict in dict.type.sys_audit_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="审核人" prop="auditBy">
        <el-input
          v-model="queryParams.auditBy"
          placeholder="請輸入审核人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核时间">
        <el-date-picker
          v-model="daterangeAuditTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="发布人" prop="releaseBy">
        <el-input
          v-model="queryParams.releaseBy"
          placeholder="請輸入发布人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="发布时间">
        <el-date-picker
          v-model="daterangeReleaseTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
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
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['electronicRecordInfo:electronicRecordInfo:export']"
        >全部導出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="literatureResourceList">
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
      <el-table-column label="審核人" align="center" prop="auditBy" width="120" sortable/>
      <el-table-column label="審核時間" align="center" prop="auditTime" width="180" sortable/>
      <el-table-column label="發布人" align="center" prop="releaseBy" width="120" sortable/>
      <el-table-column label="發布時間" align="center" prop="releaseTime" width="180" sortable/>
      <el-table-column label="錄入人" align="center" prop="createBy" width="120" sortable/>
      <el-table-column label="錄入時間" align="center" prop="createTime" width="180" sortable/>
      <el-table-column label="狀態" align="center" prop="status" fixed="right" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_audit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding" fixed="right" width="120px">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleInfo(scope.row.id)"
            v-hasPermi="['electronicRecordInfo:electronicRecordInfo:info']"
          >查看詳情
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

    <el-dialog title="文獻資源詳情" :visible.sync="infoOpen" v-if="infoOpen"  width="70%"append-to-body>
      <info :id="id" :dict="dict.type"/>
      <div slot="footer" class="dialog-footer">
        <el-button v-if="audit" type="info" @click="auditBack">返回修改</el-button>
        <el-button v-if="audit" type="primary" @click="auditConfirm">確認審核</el-button>
        <el-button v-else type="primary" @click="infoOpen = false">確 定</el-button>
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

export default {
  name: "LiteratureResourceQuery",
  components: {Info},
  dicts: ['literature_resource_type', 'sys_audit_status'],
  data() {
    return {
      filePrefix: process.env.VUE_APP_BASE_API,
      id: null,
      infoOpen: false,
      additionalFields: [],
      // 遮罩层
      loading: true,
      // 显示搜索条件
      showSearch: false,
      // 总条数
      total: 0,
      // 文献资源表格数据
      literatureResourceList: [],
      // 附加字段3时间范围
      daterangePublishDate: [],
      // 附加字段3时间范围
      daterangeAuditTime: [],
      // 附加字段3时间范围
      daterangeReleaseTime: [],
      // 查询参数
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
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    downloadFile,
    /** 查询文献资源列表 */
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
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangePublishDate = [];
      this.daterangeAuditTime = [];
      this.daterangeReleaseTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    handleInfo(id) {
      this.id = id
      this.infoOpen = true
    },
    handleExport() {
      this.download('literatureResource/literatureResource/export', {
        ...this.queryParams
      }, `literatureResource_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
