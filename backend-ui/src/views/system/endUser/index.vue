<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="用戶名稱" prop="userName">
        <el-input
          v-model="queryParams.userName"
          placeholder="請輸入用戶名稱"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="手機號碼" prop="phone">
        <el-input
          v-model="queryParams.phone"
          placeholder="請輸入手機號碼"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="電子郵箱" prop="email">
        <el-input
          v-model="queryParams.email"
          placeholder="請輸入電子郵箱"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="狀態" prop="sex">
        <el-select v-model="queryParams.status" placeholder="請選擇狀態" clearable>
          <el-option
            v-for="dict in dict.type.sys_end_user_status"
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
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:endUser:add']"
        >添加用戶
        </el-button>
      </el-col>
      <!--      <el-col :span="1.5">-->
      <!--        <el-button-->
      <!--          type="danger"-->
      <!--          plain-->
      <!--          icon="el-icon-delete"-->
      <!--          size="mini"-->
      <!--          :disabled="multiple"-->
      <!--          @click="handleDelete"-->
      <!--          v-hasPermi="['system:endUser:remove']"-->
      <!--        >刪除-->
      <!--        </el-button>-->
      <!--      </el-col>-->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:endUser:export']"
        >導出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="endUserList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55"/>
      <el-table-column label="用戶名稱" width="180" fixed="left">
        <template slot-scope="scope">
          <div style="display: flex; text-align: center;">
            <el-tag v-show="scope.row.vipFlag === '1'" effect="dark" type="success" size="mini"
                    style="margin-right: 5px">VIP
            </el-tag>
            <div :style="scope.row.vipFlag === '1' ? {color: '#13CE66'} : ''">{{ scope.row.userName }}</div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="真實姓名" prop="realName" width="180"/>
      <el-table-column label="工作單位" prop="workUnit" width="220"/>
      <!--      <el-table-column label="性別" prop="sex">-->
      <!--        <template slot-scope="scope">-->
      <!--          <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.sex"/>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <el-table-column label="手機號碼" prop="phone" width="180"/>
      <el-table-column label="電子郵箱" prop="email" width="220"/>
      <el-table-column label="國家" prop="country" width="220"/>
      <el-table-column label="地址" prop="address" width="180">
        <template slot-scope="scope">
          <span>{{ scope.row.address.replace(",", "") }}</span>
        </template>
      </el-table-column>
      <el-table-column label="積分" prop="points" width="180"/>
      <el-table-column label="登錄IP" prop="loginIp" width="180"/>
      <el-table-column label="最後登錄日期" prop="loginDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.loginDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="注冊時間" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="狀態" prop="status" fixed="right" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_end_user_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="300px" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:endUser:edit']"
          >編輯
          </el-button>
          <el-button
            v-show="scope.row.status === '0' || scope.row.status === '5'"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="audit(scope.row)"
            v-hasPermi="['system:endUser:edit']"
          >審核通過
          </el-button>
          <el-button
            v-show="scope.row.status === '0'"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="auditCancel(scope.row)"
            v-hasPermi="['system:endUser:edit']"
          >審核不通過
          </el-button>
          <el-button
            v-show="scope.row.status === '1' || scope.row.status === '3'"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="resetPwd(scope.row)"
            v-hasPermi="['system:endUser:edit']"
          >重置密碼
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:endUser:remove']"
          >刪除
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

    <!-- 添加或修改網站用戶對話框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="用戶名稱" prop="userName">
          <el-input v-model="form.userName" placeholder="請輸入用戶名稱"/>
        </el-form-item>
        <el-form-item label="密碼" prop="password" v-show="!form.id">
          <el-input v-model="form.password" type="password" placeholder="請輸入密碼"/>
        </el-form-item>
        <!--        <el-form-item label="性別" prop="sex">-->
        <!--          <el-select v-model="form.sex" placeholder="請選擇性別" style="width: 100%">-->
        <!--            <el-option-->
        <!--              v-for="dict in dict.type.sys_user_sex"-->
        <!--              :key="dict.value"-->
        <!--              :label="dict.label"-->
        <!--              :value="dict.value"-->
        <!--            ></el-option>-->
        <!--          </el-select>-->
        <!--        </el-form-item>-->
        <el-form-item label="真實姓名" prop="realName">
          <el-input v-model="form.realName" placeholder="請輸入真實姓名"/>
        </el-form-item>
        <el-form-item label="工作單位" prop="workUnit">
          <el-input v-model="form.workUnit" placeholder="請輸入工作單位"/>
        </el-form-item>
        <el-form-item label="手機號碼" prop="phone">
          <el-input v-model="form.phone" placeholder="請輸入手機號碼"/>
        </el-form-item>
        <el-form-item label="電子郵箱" prop="email">
          <el-input v-model="form.email" placeholder="請輸入電子郵箱"/>
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-cascader style="width: 100%" v-model="address" :options="areas" @change="handleAreaChange"
                       placeholder="請選擇地址"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">確 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {addEndUser, delEndUser, listEndUser, resetUserPwd, updateEndUser, updateStatus} from "@/api/system/endUser";
import {pcTextArr} from 'element-china-area-data'

export default {
  name: "EndUser",
  dicts: ['sys_user_sex', 'sys_end_user_status'],
  data() {
    return {
      areas: pcTextArr,
      address: [],
      // 遮罩層
      loading: true,
      // 選中數組
      ids: [],
      // 非單個禁用
      single: true,
      // 非多個禁用
      multiple: true,
      // 显示搜索條件
      showSearch: true,
      // 總條數
      total: 0,
      // 網站用戶表格數據
      endUserList: [],
      // 彈出層標題
      title: "",
      // 是否显示彈出層
      open: false,
      // 查詢參數
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        userName: null,
        sex: null,
        phone: null,
        email: null,
      },
      // 表單參數
      form: {},
      // 表單校驗
      rules: {
        userName: [
          {required: true, message: "用戶名稱不能為空", trigger: "blur"}
        ],
        email: [
          {required: true, message: "電子郵箱不能為空", trigger: "blur"}
        ],
        password: [
          {required: true, message: "密碼不能為空", trigger: "blur"}
        ],
        realName: [
          {required: true, message: "真實姓名不能為空", trigger: "blur"}
        ],
        workUnit: [
          {required: true, message: "工作單位不能為空", trigger: "blur"}
        ],
        phone: [
          {required: true, message: "手機號碼不能為空", trigger: "blur"}
        ],
        address: [
          {required: true, message: "地址不能為空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查詢網站用戶列表 */
    getList() {
      this.loading = true;
      listEndUser(this.queryParams).then(response => {
        this.endUserList = response.rows;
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
        userName: null,
        sex: null,
        phone: null,
        email: null,
        avatar: null,
        password: null,
        loginIp: null,
        loginDate: null,
        createTime: null,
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
      this.title = "添加網站用戶";
    },
    /** 修改按鈕操作 */
    handleUpdate(row) {
      this.reset();
      this.form = {...row};
      this.address = this.form.address.split(",")
      this.title = "修改網站用戶";
      this.open = true;
    },
    /** 提交按鈕 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        console.log(this.form)
        if (valid) {
          if (this.form.id != null) {
            updateEndUser(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addEndUser(this.form).then(response => {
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
      this.$modal.confirm('是否確認刪除網站用戶【"' + row.userName + '"】？').then(() => {
        delEndUser(row.id).then(res => {
          this.getList()
          this.$message({
            type: 'success',
            message: '刪除用戶成功'
          });
        })
      })
    },
    /** 導出按鈕操作 */
    handleExport() {
      this.download('end/user/export', {
        ...this.queryParams
      }, `endUser_${new Date().getTime()}.xlsx`)
    },
    audit(row) {
      this.$modal.confirm(`該賬號【${row.userName}】將審核通過，是否繼續？`).then(() => {
        updateStatus({userId: row.id, status: '1'}).then(response => {
          this.$modal.msgSuccess("審核成功");
          this.getList();
        });
      })
    },
    resetPwd(row) {
      this.$prompt('請輸入新密碼', '重置密碼', {
        confirmButtonText: '確定',
        cancelButtonText: '取消'
      }).then(({value}) => {
        resetUserPwd(row.id, value).then(res => {
          this.getList()
          this.$message({
            type: 'success',
            message: '密碼重置成功'
          });
        })
      })
    },
    auditCancel(row) {
      this.$prompt(`該賬號【${row.userName}】審核不通過，是否繼續？`, '審核不通過', {
        confirmButtonText: '確定',
        cancelButtonText: '取消',
        inputPlaceholder: "請輸入審核不通過原因"
      }).then(({value}) => {
        if (!value) {
          this.$modal.msgWarning("請輸入審核不通過原因");
        } else {
          updateStatus({
            userId: row.id,
            status: '5',
            reason: value
          }).then(response => {
            this.$modal.msgSuccess("審核成功");
            this.getList();
          });
        }
      })
    },
    handleAreaChange(e) {
      this.form.address = e.toString()
    }
  }
};
</script>
