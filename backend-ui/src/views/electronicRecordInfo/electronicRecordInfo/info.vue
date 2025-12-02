<template>
    <div v-loading="loading">
      <el-descriptions :column="2" border :labelStyle="{'width': '100px', 'text-align': 'center'}">
        <el-descriptions-item label="書名" :span="2">
          {{data.bookName}}
        </el-descriptions-item>
        <el-descriptions-item label="叢書名" :span="2">
          {{data.seriesBookName}}
        </el-descriptions-item>
        <el-descriptions-item label="ISBN">
          {{data.isbn}}
        </el-descriptions-item>
        <el-descriptions-item label="作者">
          {{data.author}}
        </el-descriptions-item>
        <el-descriptions-item label="出版社">
          {{data.publishingHouse}}
        </el-descriptions-item>
        <el-descriptions-item label="版次">
          {{data.publishingDate}}
        </el-descriptions-item>
        <el-descriptions-item label="簡牘通稱">
          <dict-tag :options="dict.bamboo_slips_general_called" :value="data.generalCalledId"/>
        </el-descriptions-item>
        <el-descriptions-item label="分類">
          <dict-tag :options="dict.electronic_record_category" :value="data.categoryId"/>
        </el-descriptions-item>
        <el-descriptions-item label="頁碼" :span="2">
          {{data.pagination}}
        </el-descriptions-item>
        <el-descriptions-item label="主題詞" :span="2">
          {{data.themeWord}}
        </el-descriptions-item>
        <el-descriptions-item label="中國分類號" :span="2">
          {{data.classifyNumber}}
        </el-descriptions-item>
        <el-descriptions-item label="學科編號" :span="2">
          {{data.subjectCode}}
        </el-descriptions-item>
        <el-descriptions-item label="摘要" :span="2">
          {{data.excerpt}}
        </el-descriptions-item>
        <el-descriptions-item label="封面">
          <image-preview :src="data.coverImage" :width="50" :height="50"/>
        </el-descriptions-item>
        <el-descriptions-item label="電子版">
          <el-link :href="filePrefix + data.electronicVersion" type="primary" target="_blank">點擊下載电子版</el-link>
        </el-descriptions-item>
        <el-descriptions-item label="錄入人">
          {{data.createBy}}
        </el-descriptions-item>
        <el-descriptions-item label="錄入時間">
          {{data.createTime}}
        </el-descriptions-item>
        <el-descriptions-item label="審核人">
          {{data.auditBy}}
        </el-descriptions-item>
        <el-descriptions-item label="審核時間">
          {{data.auditTime}}
        </el-descriptions-item>
        <el-descriptions-item label="發布人">
          {{data.releaseBy}}
        </el-descriptions-item>
        <el-descriptions-item label="發布時間">
          {{data.releaseTime}}
        </el-descriptions-item>
        <el-descriptions-item label="狀態" :span="2">
          <dict-tag :options="dict.sys_audit_status" :value="data.status"/>
        </el-descriptions-item>
      </el-descriptions>
    </div>
</template>

<script>


import {getElectronicRecordInfo} from "@/api/electronicRecordInfo/electronicRecordInfo";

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
  data(){
    return {
      filePrefix: process.env.VUE_APP_BASE_API,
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
      getElectronicRecordInfo(this.id).then(response => {
        this.data = response.data;
        this.loading = false
      });
    }
  }
}
</script>

<style scoped lang="scss">

</style>
