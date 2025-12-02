<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="編號" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="請輸入編號"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="漢字" prop="chineseCharacter">
        <el-input
          v-model="queryParams.chineseCharacter"
          placeholder="請輸入漢字"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="釋文" prop="annotation">
        <el-input
          v-model="queryParams.annotation"
          placeholder="請輸入釋文"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="拼音" prop="pinyin">
        <el-input
          v-model="queryParams.pinyin"
          placeholder="請輸入拼音"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="關聯簡號" prop="associationCode">
        <el-input
          v-model="queryParams.associationCode"
          placeholder="請輸入關聯簡號"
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
          v-hasPermi="['characterPattern:characterPattern:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-upload2"
          size="mini"
          @click="modalData.open = true"
          v-hasPermi="['characterPattern:characterPattern:batchAdd']"
        >批量信息導入</el-button>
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
        >批量提交</el-button>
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
        >批量取消提交</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="characterPatternList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="字編" align="center" prop="code" width="200" sortable/>
      <el-table-column label="圖像" align="center" prop="image" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.image" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="漢字" align="center" prop="chineseCharacter" sortable/>
      <el-table-column label="釋文" align="center" prop="annotation"  sortable/>
      <el-table-column label="拼音" align="center" prop="pinyin"  sortable/>
      <el-table-column label="字體" align="center" prop="fontId" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.character_pattern_font" :value="scope.row.fontId"/>
        </template>
      </el-table-column>
      <el-table-column label="關聯簡號" align="center" prop="associationCode" width="180" sortable/>
<!--      <el-table-column label="審核人" align="center" prop="auditBy"  sortable/>-->
<!--      <el-table-column label="審核時間" align="center" prop="auditTime" width="180" sortable/>-->
<!--      <el-table-column label="錄入人" align="center" prop="createBy"  sortable/>-->
<!--      <el-table-column label="錄入時間" align="center" prop="createTime" width="180" sortable/>-->
      <el-table-column label="狀態" align="center" prop="status" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_audit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="220px">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['characterPattern:characterPattern:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['characterPattern:characterPattern:remove']"
          >刪除</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleSubmit(scope.row.id)"
            v-if="scope.row.status === 1"
            v-hasPermi="['characterPattern:characterPattern:submit']"
          >提交</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelSubmit(scope.row.id)"
            v-if="scope.row.status === 2"
            v-hasPermi="['characterPattern:characterPattern:submitCancel']"
          >取消提交</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleInfo(scope.row.id)"
            v-hasPermi="['characterPattern:characterPattern:info']"
          >詳情</el-button>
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

    <!-- 添加或修改文字字形信息錄入對話框 -->
    <el-dialog :title="title" :visible.sync="open" :close-on-click-modal="false" :close-on-press-escape="false" width="50%" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="圖像" prop="image">
          <image-upload v-model="form.image" :limit="1"/>
        </el-form-item>
        <el-form-item label="漢字" prop="chineseCharacter">
          <el-input v-model="form.chineseCharacter" placeholder="請輸入漢字" :maxlength="1"/>
        </el-form-item>
        <el-form-item label="釋文" prop="annotation">
          <el-input v-model="form.annotation" placeholder="請輸入釋文" />
        </el-form-item>
        <el-form-item label="拼音" prop="pinyin">
          <el-input v-model="form.pinyin" placeholder="請輸入拼音" />
        </el-form-item>
        <el-form-item label="字體" prop="fontId">
          <el-select v-model="form.fontId" placeholder="請選擇字體" style="width: 100%" clearable>
            <el-option
              v-for="dict in dict.type.character_pattern_font"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="關聯簡號" prop="associationCode">
          <el-input v-model="form.associationCode" placeholder="請輸入關聯簡號" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">確 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="文字字形信息詳情" :visible.sync="infoOpen" v-if="infoOpen"  width="70%"append-to-body>
      <info :id="id" :dict="dict.type"/>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="infoOpen = false">確 定</el-button>
        <el-button @click="infoOpen = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listCharacterPattern, getCharacterPattern, delCharacterPattern, addCharacterPattern, updateCharacterPattern, submitAudit } from "@/api/characterPattern/characterPattern";
import Info from "@/views/characterPattern/characterPattern/info.vue";
import ExportExcelModal from "@/components/ImportExcel/index.vue";

export default {
  name: "CharacterPattern",
  components: {Info, ExportExcelModal},
  dicts: ['sys_audit_status', 'character_pattern_font'],
  data() {
    return {
      modalData: {
        title: '批量信息導入',
        open: false,
        templateUrl: 'characterPattern/characterPattern/importExcelTemplate',
        checkUrl: 'characterPattern/characterPattern/checkBatchData',
        insertUrl: 'characterPattern/characterPattern'
      },
      // 遮罩層
      loading: true,
      importOpen: false,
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
      selectDatas: [],
      // 文字字形信息錄入表格數據
      characterPatternList: [],
      // 彈出層標題
      title: "",
      // 是否显示彈出層
      open: false,
      id: null,
      infoOpen: false,
      // 發布時間時間範圍
      daterangeAuditTime: [],
      // 發布時間時間範圍
      daterangeReleaseTime: [],
      // 發布時間時間範圍
      daterangeCreateTime: [],
      // 查詢參數
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        image: null,
        code: null,
        chineseCharacter: null,
        annotation: null,
        pinyin: null,
        fontId: null,
        associationCode: null,
        status: null,
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        createBy: null,
        createTime: null,
        statusScope: "1,2",
      },
      // 表單參數
      form: {},
      // 表單校驗
      rules: {
        image: [
          { required: true, message: "圖像不能為空", trigger: "blur" }
        ],
        chineseCharacter: [
          { required: true, message: "漢字不能為空", trigger: "blur" }
        ],
        annotation: [
          { required: true, message: "釋文不能為空", trigger: "blur" }
        ],
        associationCode: [
          { required: true, message: "關聯簡號不能為空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查詢文字字形信息錄入列表 */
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
      if (null != this.daterangeCreateTime && '' != this.daterangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.daterangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.daterangeCreateTime[1];
      }
      listCharacterPattern(this.queryParams).then(response => {
        this.characterPatternList = response.rows;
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
        image: null,
        code: null,
        chineseCharacter: null,
        annotation: null,
        pinyin: null,
        fontId: null,
        associationCode: null,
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
      this.daterangeReleaseTime = [];
      this.daterangeCreateTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多選框選中數據
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.selectDatas = selection
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按鈕操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "錄入文字字形信息";
    },
    /** 修改按鈕操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCharacterPattern(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改文字字形信息";
      });
    },
    /** 提交按鈕 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCharacterPattern(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCharacterPattern(this.form).then(response => {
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
      this.$modal.confirm('是否確認刪除文字字形信息錄入編號為"' + ids + '"的數據項？').then(function() {
        return delCharacterPattern(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("刪除成功");
      }).catch(() => {});
    },
    handleInfo(id) {
      this.id = id
      this.infoOpen = true
    },
    handleBatchSubmit() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 1){
            this.$message({
              message: '已保存狀態的文字字形信息方可提交審核',
              type: 'error'
            })
            throw new Error('已保存狀態的文字字形信息方可提交審核')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否將' + this.ids.length + '條文字字形信息提交審核？').then(() => {
        submitAudit(this.ids.toString(), 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("提交成功");
        })
      })
    },
    handleBatchCancelSubmit() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 2){
            this.$message({
              message: '待審核狀態的文字字形信息方可取消提交',
              type: 'error'
            })
            throw new Error('待審核狀態的文字字形信息方可取消提交')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否取消提交此' + this.ids.length + '條文字字形信息？').then(() => {
        submitAudit(this.ids.toString(), 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    },
    handleSubmit(id) {
      this.$modal.confirm('是否將此文字字形信息提交審核？').then(() => {
        submitAudit(id, 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("提交成功");
        })
      })
    },
    handleCancelSubmit(id) {
      this.$modal.confirm('是否將此文字字形信息取消提交審核？').then(() => {
        submitAudit(id, 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    }
  }
};
</script>
