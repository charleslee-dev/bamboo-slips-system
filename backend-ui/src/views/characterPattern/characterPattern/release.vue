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
          icon="el-icon-check"
          size="mini"
          @click="handleBatchPublish"
          :disabled="multiple"
          v-hasPermi="['characterPattern:characterPattern:batchRelease']"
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
          v-hasPermi="['characterPattern:characterPattern:batchCancelRelease']"
        >批量取消發布
        </el-button>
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
      <el-table-column label="狀態" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_audit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="180px">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handlePublish(scope.row.id)"
            v-if="scope.row.status === 3"
            v-hasPermi="['characterPattern:characterPattern:release']"
          >發布
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelPublish(scope.row.id)"
            v-if="scope.row.status === 4"
            v-hasPermi="['characterPattern:characterPattern:releaseCancel']"
          >取消發布
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleInfo(scope.row.id)"
            v-hasPermi="['characterPattern:characterPattern:info']"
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

    <el-dialog title="文字字形信息詳情" :visible.sync="open" v-if="open"  width="70%"append-to-body>
      <info :id="id" :dict="dict.type"/>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="open = false">確 定</el-button>
        <el-button @click="open = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addCharacterPattern,
  delCharacterPattern,
  getCharacterPattern,
  listCharacterPattern,
  submitAudit,
  updateCharacterPattern
} from "@/api/characterPattern/characterPattern";
import Info from "@/views/characterPattern/characterPattern/info.vue";

export default {
  name: "CharacterPatternRelease",
  components: {Info},
  dicts: ['sys_audit_status', 'character_pattern_font'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: false,
      // 總條數
      total: 0,
      characterPatternList: [],
      title: "",
      open: false,
      id: null,
      selectDatas: [],
      daterangeAuditTime: [],
      daterangeReleaseTime: [],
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
        statusScope: "3,4",
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        createBy: null,
        createTime: null,
      },
      form: {},
      rules: {
        image: [
          {required: true, message: "圖像不能為空", trigger: "blur"}
        ],
        code: [
          {required: true, message: "編號不能為空", trigger: "blur"}
        ],
        chineseCharacter: [
          {required: true, message: "漢字不能為空", trigger: "blur"}
        ],
        annotation: [
          {required: true, message: "釋文不能為空", trigger: "blur"}
        ],
        pinyin: [
          {required: true, message: "拼音不能為空", trigger: "blur"}
        ],
        fontId: [
          {required: true, message: "字體不能為空", trigger: "change"}
        ],
        associationCode: [
          {required: true, message: "關聯簡號不能為空", trigger: "blur"}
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
    handleBatchPublish() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 3){
            this.$message({
              message: '已審核狀態的文字字形信息方可發布',
              type: 'error'
            })
            throw new Error('已審核狀態的文字字形信息方可發布')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否發布此' + this.ids.length + '條文字字形信息？').then(() => {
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
              message: '已發布狀態的文字字形信息方可取消發布',
              type: 'error'
            })
            throw new Error('已發布狀態的文字字形信息方可取消發布')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否取消發布此' + this.ids.length + '條文字字形信息？').then(() => {
        submitAudit(this.ids.toString(), 3).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消發布成功");
        })
      })
    },
    handlePublish(id) {
      this.$modal.confirm('確認發布此文字字形信息？').then(() => {
        submitAudit(id, 4).then(res => {
          this.infoOpen = false
          this.getList();
          this.$modal.msgSuccess("發布成功");
        })
      })
    },
    handleCancelPublish(id) {
      this.$modal.confirm('是否將此文字字形信息取消發布？').then(() => {
        submitAudit(id, 3).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消發布成功");
        })
      })
    },
    handleInfo(id) {
      this.id = id
      this.open = true
    }
  }
};
</script>
