<template>
    <div v-loading="loading">
      <el-descriptions title="基本信息" :column="2" border :labelStyle="{'width': '120px', 'text-align': 'center'}">
        <el-descriptions-item label="簡號">
          {{data.code}}
        </el-descriptions-item>
        <el-descriptions-item label="品名">
          {{data.name}}
        </el-descriptions-item>
        <el-descriptions-item label="釋文" :span="2">
          <el-row v-for="(item, index) in data.annotations" :index="index">
            <el-col>
              {{item.title}}：
              <editor v-model="item.annotation" read-only/>
            </el-col>
          </el-row>
        </el-descriptions-item>
        <el-descriptions-item label="注释" :span="2">
          {{data.note}}
        </el-descriptions-item>
        <el-descriptions-item label="通稱">
          <dict-tag :options="dict.bamboo_slips_general_called" :value="data.generalCalledId"/>
        </el-descriptions-item>
        <el-descriptions-item label="遺址">
          {{data.relics}}
        </el-descriptions-item>
        <el-descriptions-item label="時代（中歷）">
          {{data.easternEra}}
        </el-descriptions-item>
        <el-descriptions-item label="時代（西曆）">
          {{data.westernEra}}
        </el-descriptions-item>
        <el-descriptions-item label="出土时间" :span="2">
          {{data.excavationTime}}
        </el-descriptions-item>
        <el-descriptions-item label="類型">
          <dict-tag :options="dict.bamboo_slips_type" :value="data.typeId"/>
        </el-descriptions-item>
        <el-descriptions-item label="形制">
          <dict-tag :options="dict.bamboo_slips_form" :value="data.formId"/>
        </el-descriptions-item>
        <el-descriptions-item label="紋飾">
          <dict-tag :options="dict.bamboo_slips_figure" :value="data.figureId"/>
        </el-descriptions-item>
        <el-descriptions-item label="材質">
          <dict-tag :options="dict.bamboo_slips_material" :value="data.materialId"/>
        </el-descriptions-item>
        <el-descriptions-item label="字體">
          <dict-tag :options="dict.bamboo_slips_font" :value="data.fontId"/>
        </el-descriptions-item>
        <el-descriptions-item label="釋文/校記">
          {{data.name}}
        </el-descriptions-item>
        <el-descriptions-item label="具體材質">
          {{data.specificMaterial}}
        </el-descriptions-item>
        <el-descriptions-item label="完殘" >
          {{data.integrality}}
        </el-descriptions-item>
        <el-descriptions-item label="經度">
          {{data.longitude}}
        </el-descriptions-item>
        <el-descriptions-item label="緯度" >
          {{data.latitude}}
        </el-descriptions-item>
        <el-descriptions-item label="度量" :span="2">
          <el-row>
            <el-col :span="8">
              長：{{data.length}}公分
            </el-col>
            <el-col :span="8">
              寬：{{data.width}}公分
            </el-col>
            <el-col :span="8">
              厚：{{data.thickness}}公分
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="8">
              徑：{{data.path}}公分
            </el-col>
            <el-col :span="8">
              重：{{data.weight}}克
            </el-col>
          </el-row>
        </el-descriptions-item>
        <el-descriptions-item label="著錄" :span="2">
          {{data.record}}
        </el-descriptions-item>
        <el-descriptions-item label="單件/合編">
          <dict-tag :options="dict.bamboo_slips_package" :value="data.packageId"/>
        </el-descriptions-item>
        <el-descriptions-item label="關聯簡牘">
          {{data.associationCode}}
        </el-descriptions-item>
        <el-descriptions-item label="館藏地點" :span="2">
          {{data.collectionLocation}}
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

      <el-empty v-if="data.images.length === 0" description="暫無影像信息"></el-empty>
      <el-descriptions v-else title="影像信息" style="margin-top: 20px" :column="2" border direction="vertical" :contentStyle="{'text-align': 'center'}" :labelStyle="{'width': '120px', 'text-align': 'center'}">
        <el-descriptions-item v-for="item in data.images" :key="item.id" :label="item.name">
          <image-preview :src="item.url" :width="50" :height="50"/>
        </el-descriptions-item>
      </el-descriptions>
    </div>
</template>

<script>
import {getBambooSlips} from "@/api/bambooSlips/bambooSlips";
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
      loading: false
    }
  },
  created() {
    this.getInfo()
  },
  methods: {
    getInfo() {
      this.loading = true
      getBambooSlips(this.id).then(response => {
        this.data = response.data;
        this.loading = false
      });
    }
  }
}
</script>

<style scoped lang="scss">

</style>
