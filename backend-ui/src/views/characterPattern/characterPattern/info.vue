<template>
    <div v-loading="loading">
      <el-descriptions :column="2" border :labelStyle="{'width': '100px', 'text-align': 'center'}">
        <el-descriptions-item label="圖像" :span="2">
          <image-preview :src="data.image" :width="50" :height="50"/>
        </el-descriptions-item>
        <el-descriptions-item label="編號">
          {{data.code}}
        </el-descriptions-item>
        <el-descriptions-item label="漢字">
          {{data.chineseCharacter}}
        </el-descriptions-item>
        <el-descriptions-item label="釋文">
          {{data.annotation}}
        </el-descriptions-item>
        <el-descriptions-item label="拼音">
          {{data.pinyin}}
        </el-descriptions-item>
        <el-descriptions-item label="字體">
          <dict-tag :options="dict.character_pattern_font" :value="data.fontId"/>
        </el-descriptions-item>
        <el-descriptions-item label="關聯簡號">
          {{data.associationCode}}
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
        <el-descriptions-item label="狀態">
          <dict-tag :options="dict.sys_audit_status" :value="data.status"/>
        </el-descriptions-item>
      </el-descriptions>
    </div>
</template>

<script>


import {getCharacterPattern} from "@/api/characterPattern/characterPattern";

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
      data: {},
      loading: false,
    }
  },
  created() {
    this.getInfo()
  },
  methods: {
    getInfo() {
      this.loading = true
      getCharacterPattern(this.id).then(response => {
        this.data = response.data;
        this.loading = false
      });
    }
  }
}
</script>

<style scoped lang="scss">

</style>
