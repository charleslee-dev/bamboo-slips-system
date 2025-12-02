<template>
  <div v-loading="loading">
    <el-descriptions :column="2" border :labelStyle="{'width': '100px', 'text-align': 'center'}">
      <el-descriptions-item label="題名" :span="2">
        {{ data.name }}
      </el-descriptions-item>
      <el-descriptions-item label="作者">
        {{ data.author }}
      </el-descriptions-item>
      <el-descriptions-item label="作者單位">
        {{ data.authorUnit }}
      </el-descriptions-item>
      <el-descriptions-item label="來源">
        {{ data.source }}
      </el-descriptions-item>
      <el-descriptions-item label="發表時間">
        {{ data.publishDate }}
      </el-descriptions-item>
      <el-descriptions-item label="摘要" :span="2">
        {{ data.excerpt }}
      </el-descriptions-item>
      <el-descriptions-item label="關鍵詞" :span="2">
        {{ data.keyWord }}
      </el-descriptions-item>
      <el-descriptions-item label="基金資助" :span="2">
        {{ data.funded }}
      </el-descriptions-item>
      <el-descriptions-item label="主題" :span="2">
        {{ data.topic }}
      </el-descriptions-item>
      <el-descriptions-item label="專輯">
        {{ data.album }}
      </el-descriptions-item>
      <el-descriptions-item label="專題">
        {{ data.specialTopic }}
      </el-descriptions-item>
      <el-descriptions-item label="頁碼">
        {{ data.pagination }}
      </el-descriptions-item>
      <el-descriptions-item label="頁數">
        {{ data.pageSize }}
      </el-descriptions-item>
      <el-descriptions-item label="分類號">
        {{ data.categoryNumber }}
      </el-descriptions-item>
      <el-descriptions-item label="大小">
        {{ data.size }}
      </el-descriptions-item>
      <el-descriptions-item label="文獻類別" :span="2">
        <dict-tag :options="dict.literature_resource_type" :value="data.status"/>
      </el-descriptions-item>
      <el-descriptions-item :label="additionalFields[0]">
        {{ data.additionalFields1 }}
      </el-descriptions-item>
      <el-descriptions-item :label="additionalFields[1]">
        {{ data.additionalFields2 }}
      </el-descriptions-item>
      <el-descriptions-item :label="additionalFields[2]" :span="2">
        {{ data.additionalFields3 }}
      </el-descriptions-item>
      <el-descriptions-item label="原文附件" :span="2">
        <el-link type="primary" :href="filePrefix + data.annex" target="_blank">點擊下載附件</el-link>
      </el-descriptions-item>
      <el-descriptions-item label="是否投稿">
        {{ data.contributeFlag === '0' ? '否' : '是' }}
      </el-descriptions-item>
      <el-descriptions-item label="投稿人">
        {{ data.contributeByName }}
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


import {getLiteratureResource} from "@/api/literatureResource/literatureResource";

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
      filePrefix: process.env.VUE_APP_BASE_API,
      data: {},
      loading: false,
      additionalFields: []
    }
  },
  created() {
    this.getInfo()
  },
  methods: {
    getInfo() {
      this.loading = true
      getLiteratureResource(this.id).then(response => {
        this.data = response.data;
        const dicts = this.dict.literature_resource_type
        for (const dict in dicts) {
          if (this.data.typeId === dict) {
            this.additionalFields = dicts[dict - 1].raw.remark.split(";")
            break
          }
        }
        this.loading = false
      });
    }
  }
}
</script>

<style scoped lang="scss">

</style>
