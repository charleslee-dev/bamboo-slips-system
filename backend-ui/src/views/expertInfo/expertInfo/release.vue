audit.vue<template>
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
          v-hasPermi="['expertInfo:expertInfo:batchRelease']"
        >批量發佈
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
          v-hasPermi="['expertInfo:expertInfo:batchCancelRelease']"
        >批量取消發佈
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
            @click="handlePublish(scope.row.id)"
            v-if="scope.row.status === 3"
            v-hasPermi="['expertInfo:expertInfo:release']"
          >發布
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelPublish(scope.row.id)"
            v-if="scope.row.status === 4"
            v-hasPermi="['expertInfo:expertInfo:releaseCancel']"
          >取消發布
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleInfo(scope.row.id)"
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
        <el-button type="primary" @click="open = false">確 定</el-button>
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
      // 是否显示彈出層
      open: false,
      // 專利時間範圍
      daterangeAuditTime: [],
      // 專利時間範圍
      daterangeCreateTime: [],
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
        name: null,
        sex: null,
        birthday: null,
        organization: null,
        statusScope: "3,4",
        auditBy: null,
        auditTime: null,
        createBy: null,
        createTime: null,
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
    handleBatchPublish() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 3){
            this.$message({
              message: '已審核狀態的專家信息方可發布',
              type: 'error'
            })
            throw new Error('已審核狀態的專家信息方可發布')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否發布此' + this.ids.length + '條專家信息？').then(() => {
        submitAudit(this.ids.toString(), 4).then(res => {
          this.getList();
          this.$modal.msgSuccess("發布成功");
        })
      })
    },
    handleBatchCancelPublish() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 4){
            this.$message({
              message: '已發布狀態的專家信息方可取消發布',
              type: 'error'
            })
            throw new Error('已發布狀態的專家信息方可取消發布')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否取消發布此' + this.ids.length + '條專家信息？').then(() => {
        submitAudit(this.ids.toString(), 3).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消發布成功");
        })
      })
    },
    handlePublish(id) {
      this.$modal.confirm('確認發布此專家信息？').then(() => {
        submitAudit(id, 4).then(res => {
          this.infoOpen = false
          this.getList();
          this.$modal.msgSuccess("發布成功");
        })
      })
    },
    handleCancelPublish(id) {
      this.$modal.confirm('是否將此專家信息取消發布？').then(() => {
        submitAudit(id, 3).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消發布成功");
        })
      })
    }
  }
};
</script>
