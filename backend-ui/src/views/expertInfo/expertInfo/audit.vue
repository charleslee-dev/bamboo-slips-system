<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="姓名" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="請輸入姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="性別" prop="sex">
        <el-select v-model="queryParams.sex" placeholder="請選擇性別" clearable>
          <el-option
            v-for="dict in dict.type.sys_user_sex"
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
      <el-form-item label="錄入人" prop="createBy">
        <el-input
          v-model="queryParams.createBy"
          placeholder="請輸入錄入人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="錄入時間">
        <el-date-picker
          v-model="daterangeCreateTime"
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
          icon="el-icon-check"
          size="mini"
          @click="handleBatchAudit"
          :disabled="multiple"
          v-hasPermi="['expertInfo:expertInfo:batchAudit']"
        >批量審核
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-close"
          size="mini"
          @click="handleBatchCancelAudit"
          :disabled="multiple"
          v-hasPermi="['expertInfo:expertInfo:batchCancelAudit']"
        >批量取消審核
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="expertInfoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="姓名" align="center" prop="name" fixed="left" sortable/>
      <el-table-column label="性別" align="center" prop="sex" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.sex"/>
        </template>
      </el-table-column>
      <el-table-column label="出生日期" align="center" prop="birthday" width="150" sortable/>
      <el-table-column label="照片" align="center" prop="photo" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.photo" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="所屬機構" align="center" prop="organization" width="150"/>
      <el-table-column label="研究方向" align="center" prop="researchDirection"/>
      <el-table-column label="個人簡介" align="center" prop="personalProfile" width="300"/>
      <el-table-column label="主要成果" align="center" prop="mainResults" width="300"/>
      <el-table-column label="獲獎及榮譽" align="center" prop="awardsAndHonor" width="300"/>
      <el-table-column label="代表論文" align="center" prop="representativeThesis" width="300"/>
      <el-table-column label="專著" align="center" prop="monograph" width="300"/>
      <el-table-column label="專利" align="center" prop="patent" width="300"/>
<!--      <el-table-column label="審核人" align="center" prop="auditBy"/>-->
<!--      <el-table-column label="審核時間" align="center" prop="auditTime" width="180"/>-->
<!--      <el-table-column label="錄入人" align="center" prop="createBy"/>-->
<!--      <el-table-column label="錄入時間" align="center" prop="createTime" width="180"/>-->
      <el-table-column label="狀態" align="center" prop="status" fixed="right">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_audit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="180">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleAudit(scope.row.id, '審核簡牘信息', true)"
            v-if="scope.row.status === 2"
            v-hasPermi="['expertInfo:expertInfo:audit']"
          >審核
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelAudit(scope.row.id)"
            v-if="scope.row.status === 3"
            v-hasPermi="['expertInfo:expertInfo:auditCancel']"
          >取消審核
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleAudit(scope.row.id, '簡牘信息詳情', false)"
            v-hasPermi="['expertInfo:expertInfo:info']"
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

    <el-dialog title="專家信息詳情" :visible.sync="open" v-if="open"  width="70%"append-to-body>
      <info :id="id" :dict="dict.type"/>
      <div slot="footer" class="dialog-footer">
        <el-button v-if="audit" type="info" @click="auditBack">返回修改</el-button>
        <el-button v-if="audit" type="primary" @click="auditConfirm">確認審核</el-button>
        <el-button v-else type="primary" @click="open = false">確 定</el-button>
        <el-button @click="open = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listExpertInfo, submitAudit} from "@/api/expertInfo/expertInfo";
import Info from "@/views/expertInfo/expertInfo/info.vue";

export default {
  name: "ExpertInfo",
  components: {Info},
  dicts: ['sys_audit_status', 'sys_user_sex'],
  data() {
    return {
      audit: false,
      // 遮罩層
      loading: true,
      // 選中數組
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
      // 專家信息錄入表格數據
      expertInfoList: [],
      // 彈出層標題
      title: "",
      // 是否显示彈出層
      open: false,
      // 專利時間範圍
      daterangeAuditTime: [],
      // 專利時間範圍
      daterangeCreateTime: [],
      // 查詢參數
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        sex: null,
        birthday: null,
        organization: null,
        statusScope: "2,3",
        auditBy: null,
        auditTime: null,
        createBy: null,
        createTime: null,
      },
      // 表單參數
      form: {},
      // 表單校驗
      rules: {
        name: [
          {required: true, message: "姓名不能為空", trigger: "blur"}
        ],
        sex: [
          {required: true, message: "性別不能為空", trigger: "change"}
        ],
        birthday: [
          {required: true, message: "出生日期不能為空", trigger: "blur"}
        ],
        photo: [
          {required: true, message: "照片不能為空", trigger: "blur"}
        ],
        organization: [
          {required: true, message: "所屬機構不能為空", trigger: "blur"}
        ],
        researchDirection: [
          {required: true, message: "研究方向不能為空", trigger: "blur"}
        ],
        personalProfile: [
          {required: true, message: "個人簡介不能為空", trigger: "blur"}
        ],
        status: [
          {required: true, message: "狀態不能為空", trigger: "change"}
        ],
        createBy: [
          {required: true, message: "錄入人不能為空", trigger: "blur"}
        ],
        createTime: [
          {required: true, message: "錄入時間不能為空", trigger: "blur"}
        ],
        updateTime: [
          {required: true, message: "更新時間不能為空", trigger: "blur"}
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查詢專家信息錄入列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeAuditTime && '' != this.daterangeAuditTime) {
        this.queryParams.params["beginAuditTime"] = this.daterangeAuditTime[0];
        this.queryParams.params["endAuditTime"] = this.daterangeAuditTime[1];
      }
      if (null != this.daterangeCreateTime && '' != this.daterangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.daterangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.daterangeCreateTime[1];
      }
      listExpertInfo(this.queryParams).then(response => {
        this.expertInfoList = response.rows;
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
        sex: '0',
        birthday: null,
        photo: null,
        organization: null,
        researchDirection: null,
        personalProfile: null,
        mainResults: null,
        awardsAndHonor: null,
        representativeThesis: null,
        monograph: null,
        patent: null,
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
      this.daterangeCreateTime = [];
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
    handleInfo(id) {
      this.id = id
      this.open = true
    },
    handleBatchAudit() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 2) {
            this.$message({
              message: '待審核狀態的專家信息方可通過審核',
              type: 'error'
            })
            throw new Error('待審核狀態的專家信息方可通過審核')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否通過此' + this.ids.length + '條專家信息審核？').then(() => {
        submitAudit(this.ids.toString(), 3).then(res => {
          this.getList();
          this.$modal.msgSuccess("審核成功");
        })
      })
    },
    handleBatchCancelAudit() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 3) {
            this.$message({
              message: '已審核狀態的專家信息方可取消審核',
              type: 'error'
            })
            throw new Error('已審核狀態的專家信息方可取消審核')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否取消審核此' + this.ids.length + '條專家信息？').then(() => {
        submitAudit(this.ids.toString(), 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消審核成功");
        })
      })
    },
    handleAudit(id, title, audit) {
      this.id = id
      this.title = title
      this.audit = audit
      this.open = true
    },
    auditBack() {
      this.$modal.confirm('確定將此專家信息返回修改？').then(() => {
        submitAudit(this.id, 1).then(res => {
          this.open = false
          this.getList();
          this.$modal.msgSuccess("返回修改成功");
        })
      })
    },
    auditConfirm() {
      this.$modal.confirm('確認通過此專家信息審核？').then(() => {
        submitAudit(this.id, 3).then(res => {
          this.open = false
          this.getList();
          this.$modal.msgSuccess("審核成功");
        })
      })
    },
    handleCancelAudit(id) {
      this.$modal.confirm('是否將此專家信息取消審核？').then(() => {
        submitAudit(id, 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消審核成功");
        })
      })
    }
  }
};
</script>
