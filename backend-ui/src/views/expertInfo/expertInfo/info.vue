<template>
  <div v-loading="loading">
    <div style="width: 100%;height: 180px; display: flex">
      <div style="width: 92%; display: flex; flex-direction: column">
        <div style="display: flex; height: 100%; width: 100%">
          <div class="label">姓名</div>
          <div class="content">{{data.name}}</div>
        </div>
        <div style="display: flex; height: 100%; width: 100%">
          <div class="label">性別</div>
          <div class="content">
            <dict-tag :options="dict.sys_user_sex" :value="data.sex"/>
          </div>
        </div>
        <div style="display: flex; height: 100%; width: 100%">
          <div class="label">出生日期</div>
          <div class="content">{{data.birthday}}</div>
        </div>
        <div style="display: flex; height: 100%; width: 100%">
          <div class="label">所屬機構</div>
          <div class="content">{{data.organization}}</div>
        </div>
      </div>
      <div style="width: 8%; height: 100%;">
        <image-preview :src="data.photo" height="100%" width="100%"/>
      </div>
    </div>
    <el-descriptions :column="2" border :labelStyle="{'width': '100px', 'text-align': 'center'}">
      <el-descriptions-item label="研究方向" :span="2">
        {{ data.researchDirection }}
      </el-descriptions-item>
      <el-descriptions-item label="個人簡介" :span="2">
        {{ data.personalProfile }}
      </el-descriptions-item>
      <el-descriptions-item label="主要成果" :span="2">
        {{ data.mainResults }}
      </el-descriptions-item>
      <el-descriptions-item label="獲獎及榮譽" :span="2">
        {{ data.awardsAndHonor }}
      </el-descriptions-item>
      <el-descriptions-item label="代表論文" :span="2">
        {{ data.representativeThesis }}
      </el-descriptions-item>
      <el-descriptions-item label="專著" :span="2">
        {{ data.monograph }}
      </el-descriptions-item>
      <el-descriptions-item label="專利" :span="2">
        {{ data.patent }}
      </el-descriptions-item>
      <el-descriptions-item label="錄入人">
        {{ data.createBy }}
      </el-descriptions-item>
      <el-descriptions-item label="錄入時間">
        {{ data.createTime }}
      </el-descriptions-item>
      <el-descriptions-item label="審核人">
        {{ data.auditBy }}
      </el-descriptions-item>
      <el-descriptions-item label="審核時間">
        {{ data.auditTime }}
      </el-descriptions-item>
      <el-descriptions-item label="發布人">
        {{ data.releaseBy }}
      </el-descriptions-item>
      <el-descriptions-item label="發布時間">
        {{ data.releaseTime }}
      </el-descriptions-item>
      <el-descriptions-item label="狀態" :span="12">
        <dict-tag :options="dict.sys_audit_status" :value="data.status"/>
      </el-descriptions-item>
    </el-descriptions>
  </div>
</template>

<script>


import {getExpertInfo} from "@/api/expertInfo/expertInfo";

export default {
  props: {
    value: [String, Object, Array],
    id: {
      type: Number,
      default: 0,
    },
    dict: {
      type: Object,
      default: {}
    }
  },
  data() {
    return {
      data: {},
      loading: false
    }
  },
  created() {
    this.getInfo()
  },
  methods: {
    getInfo() {
      this.loading = true
      getExpertInfo(this.id).then(response => {
        this.data = response.data;
        this.loading = false
      });
    }
  }
}
</script>

<style scoped lang="scss">
.label {
  width: 100px;
  height: 100%;
  padding: 10px;
  background: #fafafa;
  color: #909399;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px solid #e6ebf5;
  border-bottom: none;
  border-right: none;
}

.content {
  width: 1090px;
  padding: 10px;
  border: 1px solid #e6ebf5;
  border-bottom: none;
}
</style>
