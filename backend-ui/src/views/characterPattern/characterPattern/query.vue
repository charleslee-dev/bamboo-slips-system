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
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['characterPattern:characterPattern:export']"
        >全部導出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="characterPatternList">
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
      <el-table-column label="審核人" align="center" prop="auditBy" width="120" sortable/>
      <el-table-column label="審核時間" align="center" prop="auditTime" width="180" sortable/>
      <el-table-column label="發布人" align="center" prop="releaseBy" width="120" sortable/>
      <el-table-column label="發布時間" align="center" prop="releaseTime" width="180" sortable/>
      <el-table-column label="錄入人" align="center" prop="createBy" width="120" sortable/>
      <el-table-column label="錄入時間" align="center" prop="createTime" width="180" sortable/>
      <el-table-column label="狀態" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_audit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right" width="120px">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleInfo(scope.row.id)"
            v-hasPermi="['characterPattern:characterPattern:info']"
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
import {listCharacterPattern} from "@/api/characterPattern/characterPattern";
import Info from "@/views/characterPattern/characterPattern/info.vue";

export default {
  name: "CharacterPatternQuery",
  components: {Info},
  dicts: ['sys_audit_status', 'character_pattern_font'],
  data() {
    return {
      loading: true,
      showSearch: false,
      // 總條數
      total: 0,
      characterPatternList: [],
      open: false,
      id: null,
      daterangeAuditTime: [],
      daterangeReleaseTime: [],
      daterangeCreateTime: [],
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
    handleInfo(id) {
      this.id = id
      this.open = true
    },
    handleExport() {
      this.download('characterPattern/characterPattern/export', {
        ...this.queryParams
      }, `type_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
