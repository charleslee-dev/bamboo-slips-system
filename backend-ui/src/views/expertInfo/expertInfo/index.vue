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
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['expertInfo:expertInfo:add']"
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
          v-hasPermi="['expertInfo:expertInfo:batchAdd']"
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
          v-hasPermi="['expertInfo:expertInfo:batchSubmit']"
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
          v-hasPermi="['expertInfo:expertInfo:batchCancelSubmit']"
        >批量取消提交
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
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="220">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['expertInfo:expertInfo:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['expertInfo:expertInfo:remove']"
          >刪除
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleSubmit(scope.row.id)"
            v-if="scope.row.status === 1"
            v-hasPermi="['expertInfo:expertInfo:submit']"
          >提交
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelSubmit(scope.row.id)"
            v-if="scope.row.status === 2"
            v-hasPermi="['expertInfo:expertInfo:submitCancel']"
          >取消提交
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

    <export-excel-modal
      :options='modalData'
      @getList="getList"
    />

    <!-- 添加或修改專家信息錄入對話框 -->
    <el-dialog :title="title" :visible.sync="open" :close-on-click-modal="false" :close-on-press-escape="false"
               width="50%" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">

        <el-row>
          <el-col :span="12">
            <el-row>
              <el-col>
                <el-form-item label="姓名" prop="name">
                  <el-input v-model="form.name" placeholder="請輸入姓名"/>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col>
                <el-form-item label="性別" prop="sex">
                  <el-radio-group v-model="form.sex">
                    <el-radio
                      v-for="dict in dict.type.sys_user_sex"
                      :key="dict.value"
                      :label="dict.value"
                    >{{ dict.label }}
                    </el-radio>
                  </el-radio-group>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col>
                <el-form-item label="出生日期" prop="birthday">
                  <el-date-picker clearable
                                  v-model="form.birthday"
                                  type="date"
                                  value-format="yyyy-MM-dd"
                                  placeholder="請選擇出生日期" style="width: 100%">
                  </el-date-picker>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col>
                <el-form-item label="所屬機構" prop="organization">
                  <el-input v-model="form.organization" type="text" placeholder="請輸入內容"/>
                </el-form-item>
              </el-col>
            </el-row>
          </el-col>
          <el-col :span="12">
            <el-form-item label="照片" prop="photo">
              <image-upload v-model="form.photo" :limit="1" :fileType="['png', 'jpg']"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="研究方向" prop="researchDirection">
          <el-input v-model="form.researchDirection" type="textarea" placeholder="請輸入研究方向"/>
        </el-form-item>
        <el-form-item label="個人簡介" prop="personalProfile">
          <el-input v-model="form.personalProfile" type="textarea" placeholder="請輸入個人簡介"/>
        </el-form-item>
        <el-form-item label="主要成果" prop="mainResults">
          <el-input v-model="form.mainResults" type="textarea" placeholder="請輸入主要成果"/>
        </el-form-item>
        <el-form-item label="獲獎及榮譽" prop="awardsAndHonor">
          <el-input v-model="form.awardsAndHonor" type="textarea" placeholder="請輸入獲獎及榮譽"/>
        </el-form-item>
        <el-form-item label="代表論文" prop="representativeThesis">
          <el-input v-model="form.representativeThesis" type="textarea" placeholder="請輸入代表論文"/>
        </el-form-item>
        <el-form-item label="專著" prop="monograph">
          <el-input v-model="form.monograph" type="textarea" placeholder="請輸入專著"/>
        </el-form-item>
        <el-form-item label="專利" prop="patent">
          <el-input v-model="form.patent" type="textarea" placeholder="請輸入專利"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">確 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="專家信息詳情" :visible.sync="infoOpen" v-if="infoOpen" width="70%" append-to-body>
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
  addExpertInfo,
  delExpertInfo,
  getExpertInfo,
  listExpertInfo,
  submitAudit,
  updateExpertInfo
} from "@/api/expertInfo/expertInfo";
import ExportExcelModal from "@/components/ImportExcel/index.vue";
import Info from "@/views/expertInfo/expertInfo/info.vue";

export default {
  name: "ExpertInfo",
  components: {Info, ExportExcelModal},
  dicts: ['sys_audit_status', 'sys_user_sex'],
  data() {
    return {
      modalData: {
        title: '批量信息導入',
        open: false,
        templateUrl: 'expertInfo/expertInfo/importExcelTemplate',
        checkUrl: 'expertInfo/expertInfo/checkBatchData',
        insertUrl: 'expertInfo/expertInfo'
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
        status: null,
        auditBy: null,
        auditTime: null,
        createBy: null,
        createTime: null,
        statusScope: "1,2",
      },
      // 表單參數
      form: {},
      selectDatas: [],
      // 表單校驗
      rules: {
        name: [
          {required: true, message: "姓名不能為空", trigger: "blur"}
        ],
        sex: [
          {required: true, message: "性別不能為空", trigger: "change"}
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
    /** 新增按鈕操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "錄入專家信息";
    },
    /** 修改按鈕操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getExpertInfo(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改專家信息";
      });
    },
    /** 提交按鈕 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateExpertInfo(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addExpertInfo(this.form).then(response => {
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
      this.$modal.confirm('是否確認刪除專家信息錄入編號為"' + ids + '"的數據項？').then(function () {
        return delExpertInfo(ids);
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
              message: '已保存狀態的專家信息方可提交審核',
              type: 'error'
            })
            throw new Error('已保存狀態的專家信息方可提交審核')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否將' + this.ids.length + '條專家信息提交審核？').then(() => {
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
              message: '待審核狀態的專家信息方可取消提交',
              type: 'error'
            })
            throw new Error('待審核狀態的專家信息方可取消提交')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否取消提交此' + this.ids.length + '條專家信息？').then(() => {
        submitAudit(this.ids.toString(), 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    },
    handleSubmit(id) {
      this.$modal.confirm('是否將此專家信息提交審核？').then(() => {
        submitAudit(id, 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("提交成功");
        })
      })
    },
    handleCancelSubmit(id) {
      this.$modal.confirm('是否將此專家信息取消提交審核？').then(() => {
        submitAudit(id, 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    }
  }
};
</script>
