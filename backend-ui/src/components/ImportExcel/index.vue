<template>
  <div>

    <el-dialog :title="options.title" :visible.sync="options.open" v-if="options.open" width="500px">

      <el-descriptions :column="1">
        <el-descriptions-item label="模板下載">
          <el-link type="primary" @click="downloadTemplate">點擊下載Excel模板</el-link>
        </el-descriptions-item>
        <el-descriptions-item label="選擇導入文件">
          <file-upload @remove="resetData" v-model="file" :chinese="false" :fileType="['xlsx']" :limit="1" :fileSize="5"/>
        </el-descriptions-item>
      </el-descriptions>

      <el-divider>
        <el-button type="text" @click="checkData" :disabled="!file">開始數據校驗</el-button>
      </el-divider>
      <el-descriptions>
        <el-descriptions-item label="總條數">
          {{ data.successData.length + data.failData.length }}條
        </el-descriptions-item>
        <el-descriptions-item label="校驗通過">
          {{ data.successData.length }}條
        </el-descriptions-item>
        <el-descriptions-item label="校驗失敗">
          {{ data.failData.length }}條
        </el-descriptions-item>
      </el-descriptions>
      <el-table v-if="data.failData.length > 0" :data="data.failData" size="mini" empty-text="暫無校驗失敗數據"
                max-height="300" border>
        <el-table-column
          prop="line"
          align="center"
          width="50"
          label="行數">
        </el-table-column>
        <el-table-column
          prop="reason"
          align="center"
          label="錯誤原因">
        </el-table-column>
      </el-table>

      <div slot="footer" class="dialog-footer">
        <el-button type="primary" :disabled="data.successData.length === 0" @click="importData">導入數據</el-button>
        <el-button @click="options.open=false">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="數據導入中……" :visible.sync="progressOpen" center :close-on-click-modal="false" :close-on-press-escape="false" :show-close="false">
      <el-progress :text-inside="true" :stroke-width="26" :percentage="progress"/>
    </el-dialog>

  </div>
</template>

<script>
import {importBatchFile, insertBatchData} from "@/components/ImportExcel/index";

export default {
  props: {
    options: {
      type: Object,
      default: () => {
        return {
          open: false,
          title: '',
          templateUrl: '',
          checkUrl: '',
          insertUrl: ''
        }
      }
    }
  },
  data() {
    return {
      progressOpen: false,
      progress: 0,
      file: undefined,
      data: {
        successData: [],
        failData: []
      }
    }
  },
  methods: {
    resetData() {
      this.data = {
        successData: [],
        failData: []
      }
    },
    downloadTemplate() {
      this.download(this.options.templateUrl, {}, `template_${new Date().getTime()}.xlsx`)
    },
    checkData() {
      const loading = this.$loading({
        lock: true,
        text: 'Loading',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      });
      importBatchFile(this.options.checkUrl, this.file).then(res => {
        this.data = res.data
        loading.close()
      })
    },
    importData() {
      this.progressOpen = true
      this.progress = 0
      let finish = 0
      this.data.successData.forEach(data => {
        insertBatchData(this.options.insertUrl, data).then(res => {
          finish++
          this.progress = (finish/this.data.successData.length) * 100
          if (this.progress === 100) {
            this.$emit('getList')
            setTimeout(() => {
              this.file = ''
              this.resetData()
              this.progressOpen = false
              this.options.open = false
            }, 500)
          }
        }).catch(() =>{
          setTimeout(() =>{
            this.progressOpen = false
          }, 3000)
        })
      })
    }
  }
}
</script>

<style scoped lang="scss">

</style>
