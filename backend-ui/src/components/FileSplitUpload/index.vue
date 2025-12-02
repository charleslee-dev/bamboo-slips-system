<template>
  <div style="width: 100%;">

    <div v-if="!file">
      <uploader :options="options" :autoStart="false" :fileStatusText="{
					               success: '上傳成功',
					                error: '上傳失敗',
					                uploading: '正在上傳',
					                paused: '暫停上傳',
					                waiting: '等待上傳'
					          }"
                @file-success="onFileSuccess" @file-added="fileAdded" @file-error="onFileError"
                class="uploader-example">
        <uploader-unsupport></uploader-unsupport>
        <uploader-drop>
          <uploader-btn :attrs="attrs" single>選擇文件</uploader-btn>
        </uploader-drop>
        <uploader-list></uploader-list>
      </uploader>
    </div>
    <div v-else>
      <el-tag
        closable
        type="primary"
        @close="removeFile"
      >
        {{file}}
      </el-tag>
    </div>
  </div>

</template>

<script>

import {getToken} from "@/utils/auth";

export default {
  name: "FileSplitUpload",
  props: {
    file: {
      type: String,
      default: ""
    }
  },
  data() {
    return {
      options: {
        chunkSize: 5 * 1024 * 1024,
        testChunks: false,
        baseUrl: process.env.VUE_APP_BASE_API,
        target: process.env.VUE_APP_BASE_API + "/common/splitUpload", // 上傳文件服務器地址
        headers: {
          Authorization: "Bearer " + getToken(),
        },
        allowDuplicateUploads: false,
        isDirectory: false,
        singleFile: true
      },
      attrs: {
        accept: "['pdf', 'doc', 'docx', 'txt']" //接受文件類型
      }
    }
  },
  methods: {
    //大文件上傳標籤刪除
    handleClose() {
      console.log("handleClose")
    },
    //大文件上傳所需
    fileAdded(file) {
      //選擇文件后暫停文件上傳，上傳時手動啟動
      file.pause()
    },
    onFileError(file) {
      console.log('error', file)
    },
    onFileSuccess(rootFile, file, response, chunk) {
      this.$emit("getFile", response)
    },
    removeFile() {
      this.file = ""
    }
  }
}
</script>
<style scoped>
h1,
h2 {
  font-weight: normal;
}

ul {
  list-style-type: none;
  padding: 0;
}

li {
  display: inline-block;
}

.uploader-list > ul > li {
  width: 100%;
  color: red;
  margin-bottom: 0;
}

a {
  color: #42b983;
}

.fileupload {
  width: 50%;
  margin-left: 25%;
}
</style>
