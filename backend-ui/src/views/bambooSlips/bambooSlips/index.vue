<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="75px">
      <el-form-item label="簡號" prop="code">
        <el-input
          v-model="queryParams.code"
          placeholder="請輸入簡號"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="品名" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="請輸入品名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="通稱" prop="generalCalledId">
        <el-select v-model="queryParams.generalCalledId" placeholder="請選擇通稱" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_general_called"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="遺址" prop="relics">
        <el-input
          v-model="queryParams.relics"
          placeholder="請輸入遺址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="時代" prop="easternEraId">
        <el-select v-model="queryParams.easternEraId" placeholder="請選擇時代" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_eastern_era"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="類型" prop="typeId">
        <el-select v-model="queryParams.typeId" placeholder="請選擇類型" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="形制" prop="formId">
        <el-select v-model="queryParams.formId" placeholder="請選擇形制" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_form"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="紋飾" prop="figureId">
        <el-select v-model="queryParams.figureId" placeholder="請選擇紋飾" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_figure"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="材質" prop="materialId">
        <el-select v-model="queryParams.materialId" placeholder="請選擇材質" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_material"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="字體" prop="fontId">
        <el-select v-model="queryParams.fontId" placeholder="請選擇字體" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_font"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="著錄" prop="record">
        <el-input
          v-model="queryParams.record"
          placeholder="請輸入著錄"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="單件/合編" prop="packageId">
        <el-select v-model="queryParams.packageId" placeholder="請選擇單件/合編" clearable>
          <el-option
            v-for="dict in dict.type.bamboo_slips_package"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="館藏地點" prop="collectionLocation">
        <el-input
          v-model="queryParams.collectionLocation"
          placeholder="請輸入館藏地點"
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
      <el-form-item label="錄入人" prop="createBy">
        <el-input
          v-model="queryParams.createBy"
          placeholder="請輸入錄入人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="錄入時間" prop="createTime">
        <el-date-picker clearable
                        v-model="queryParams.createTime"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="請選擇錄入時間">
        </el-date-picker>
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
          v-hasPermi="['bambooSlips:bambooSlips:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-upload2"
          size="mini"
          @click="importInfoOption.open = true"
          v-hasPermi="['bambooSlips:bambooSlips:batchAdd']"
        >批量信息導入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-upload2"
          size="mini"
          @click="importImageOption.open = true"
          v-hasPermi="['bambooSlips:bambooSlips:batchImageAdd']"
        >批量影像導入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-check"
          size="mini"
          @click="batchHandleSubmitAudit"
          :disabled="multiple"
          v-hasPermi="['bambooSlips:bambooSlips:batchSubmit']"
        >批量提交
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-close"
          size="mini"
          @click="batchHandleCancelSubmitAudit"
          :disabled="multiple"
          v-hasPermi="['bambooSlips:bambooSlips:batchCancelSubmit']"
        >批量取消提交
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="bambooSlipsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="簡號" align="center" prop="code" fixed="left" sortable/>
      <!--      <el-table-column label="品名" align="center" prop="name" fixed="left" width="120" sortable/>-->
      <el-table-column label="通稱" align="center" prop="generalCalledId" width="120" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_general_called" :value="scope.row.generalCalledId"/>
        </template>
      </el-table-column>
      <el-table-column label="遺址" align="center" prop="relics" width="120" sortable/>
      <!--      <el-table-column label="時代" align="center" prop="easternEraId" width="120" sortable>-->
      <!--        <template slot-scope="scope">-->
      <!--          <dict-tag :options="dict.type.bamboo_slips_eastern_era" :value="scope.row.easternEraId"/>-->
      <!--          <span v-if="scope.row.westernEra">({{ scope.row.westernEra }})</span>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <!--      <el-table-column label="出土時間" align="center" prop="excavationTime" width="120"/>-->
      <el-table-column label="類型" align="center" prop="typeId" width="120" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_type" :value="scope.row.typeId"/>
        </template>
      </el-table-column>
      <el-table-column label="形制" align="center" prop="formId" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_form" :value="scope.row.formId"/>
        </template>
      </el-table-column>
      <el-table-column label="紋飾" align="center" prop="figureId" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_figure" :value="scope.row.figureId"/>
        </template>
      </el-table-column>
      <el-table-column label="材質" align="center" prop="materialId" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.bamboo_slips_material" :value="scope.row.materialId"/>
        </template>
      </el-table-column>
      <!--      <el-table-column label="字體" align="center" prop="fontId" sortable>-->
      <!--        <template slot-scope="scope">-->
      <!--          <dict-tag :options="dict.type.bamboo_slips_font" :value="scope.row.fontId"/>-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <!--      <el-table-column label="經度" align="center" prop="longitude" width="120" sortable/>-->
      <!--      <el-table-column label="緯度" align="center" prop="latitude" width="120" sortable/>-->
      <!--      <el-table-column label="著錄" align="center" prop="record" width="120" sortable/>-->
      <!--      <el-table-column label="單件/合編" align="center" prop="packageId" sortable>-->
      <!--        <template slot-scope="scope">-->
      <!--          <dict-tag :options="dict.type.bamboo_slips_package" :value="scope.row.packageId" />-->
      <!--        </template>-->
      <!--      </el-table-column>-->
      <!--      <el-table-column label="館藏地點" align="center" prop="collectionLocation" width="120" sortable/>-->
      <!--      <el-table-column label="審核人" align="center" prop="auditBy" sortable/>-->
      <!--      <el-table-column label="審核時間" align="center" prop="auditTime" width="180" sortable/>-->
      <!--      <el-table-column label="錄入人" align="center" prop="createBy" sortable/>-->
      <!--      <el-table-column label="錄入時間" align="center" prop="createTime" width="180" sortable/>-->
      <el-table-column label="狀態" align="center" prop="status" fixed="right" sortable>
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_audit_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpload(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['bambooSlips:bambooSlips:upload']"
          >上傳
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-s-flag"
            @click="handleMark(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['bambooSlips:bambooSlips:mark']"
          >標注
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['bambooSlips:bambooSlips:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-if="scope.row.status === 1"
            v-hasPermi="['bambooSlips:bambooSlips:remove']"
          >刪除
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleSubmitAudit(scope.row.id, 2)"
            v-if="scope.row.status === 1"
            v-hasPermi="['bambooSlips:bambooSlips:submit']"
          >提交
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancelSubmitAudit(scope.row.id)"
            v-if="scope.row.status === 2"
            v-hasPermi="['bambooSlips:bambooSlips:submitCancel']"
          >取消提交
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-info"
            @click="handleInfo(scope.row)"
            v-hasPermi="['bambooSlips:bambooSlips:info']"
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

    <export-excel-modal
      :options='importInfoOption'
      @getList="getList"
    />

    <export-excel-modal
      :options='importImageOption'
      @getList="getList"
    />

    <!-- 添加或修改簡牘信息錄入對話框 -->
    <el-dialog :title="title" :visible.sync="open" width="50%" :close-on-click-modal="false"
               :close-on-press-escape="false" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="90px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="簡號" prop="code">
              <el-input v-model="form.code" placeholder="請輸入簡號"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="品名" prop="name">
              <el-input v-model="form.name" placeholder="請輸入品名"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item>
              <template slot="label">
                釋文
                <el-button style="padding: 0" @click="addAnnotation" type="text" icon="el-icon-plus" circle
                           size="mini"></el-button>
              </template>
              <div v-for="(item, index) in annotations" :index="index"
                   style="display: flex; width: 100%; align-items: center; justify-content: center; margin-bottom: 10px">
                <div style="width: 10%; text-align: center; font-weight: bolder">
                  <el-tag closable @close="removeAnnotation(index)">
                    {{ item.title }}
                  </el-tag>
                </div>
                <div style="width: 90%">
                  <editor v-model="item.annotation" :min-height="50" simple-toolbar/>
                </div>
              </div>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="註釋" prop="note">
              <el-input v-model="form.note" placeholder="請輸入註釋"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="通稱" prop="generalCalledId">
              <el-select v-model="form.generalCalledId" placeholder="請選擇通稱" style="width: 100%">
                <el-option
                  v-for="dict in dict.type.bamboo_slips_general_called"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="遺址" prop="relics">
              <el-input v-model="form.relics" placeholder="請輸入遺址"/>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row>
          <el-col :span="12">
            <el-form-item label="時代中歷" prop="easternEra">
              <el-input v-model="form.easternEra" placeholder="請輸入時代中曆"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="時代西曆" prop="westernEra">
              <el-input v-model="form.westernEra" placeholder="請輸入時代西曆"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="24">
            <el-form-item label="出土時間" prop="excavationTime">
              <el-date-picker clearable
                              v-model="form.excavationTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="請選擇出土時間" style="width: 100%">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="類型" prop="typeId">
              <el-select v-model="form.typeId" placeholder="請選擇類型" style="width: 100%">
                <el-option
                  v-for="dict in dict.type.bamboo_slips_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="形制" prop="formId">
              <el-select v-model="form.formId" placeholder="請選擇形制" style="width: 100%" clearable>
                <el-option
                  v-for="dict in dict.type.bamboo_slips_form"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="紋飾" prop="figureId">
              <el-select v-model="form.figureId" placeholder="請選擇紋飾" style="width: 100%" clearable>
                <el-option
                  v-for="dict in dict.type.bamboo_slips_figure"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="材質" prop="materialId">
              <el-select v-model="form.materialId" placeholder="請選擇材質" style="width: 100%" clearable>
                <el-option
                  v-for="dict in dict.type.bamboo_slips_material"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="字體" prop="fontId">
              <el-select v-model="form.fontId" placeholder="請選擇字體" style="width: 100%" clearable>
                <el-option
                  v-for="dict in dict.type.bamboo_slips_font"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="釋文/校記" prop="annotationProofreading">
              <el-input v-model="form.annotationProofreading" placeholder="請輸入釋文/校記"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="具體材質" prop="specificMaterial">
              <el-input v-model="form.specificMaterial" placeholder="請輸入具體材質"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="完殘" prop="integrality">
              <el-input v-model="form.integrality" placeholder="請輸入完殘"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="經度" prop="longitude">
              <el-input v-model="form.longitude" placeholder="請輸入經度"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="緯度" prop="latitude">
              <el-input v-model="form.latitude" placeholder="請輸入緯度"/>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="度量">
          <el-row>
            <el-col :span="8">
              <el-form-item label="長" prop="length" label-width="50px">
                <el-input v-model="form.length" placeholder="請輸入長度">
                  <template slot="append">公分</template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="寬" prop="width" label-width="50px">
                <el-input v-model="form.width" placeholder="請輸入寬度">
                  <template slot="append">公分</template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="厚" prop="thickness" label-width="50px">
                <el-input v-model="form.thickness" placeholder="請輸入厚度">
                  <template slot="append">公分</template>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>

          <el-row style="margin-top: 20px">
            <el-col :span="8">
              <el-form-item label="徑" prop="path" label-width="50px">
                <el-input v-model="form.path" placeholder="請輸入直徑">
                  <template slot="append">公分</template>
                </el-input>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="重" prop="weight" label-width="50px">
                <el-input v-model="form.weight" placeholder="請輸入重量">
                  <template slot="append">克</template>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>

        </el-form-item>

        <el-form-item label="著錄" prop="record">
          <el-input v-model="form.record" placeholder="請輸入著錄"/>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="單件/合編" prop="packageId">
              <el-select v-model="form.packageId" placeholder="請選擇單件/合編" style="width: 100%" clearable>
                <el-option
                  v-for="dict in dict.type.bamboo_slips_package"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="關聯簡牘" prop="associationCode">
              <el-input v-model="form.associationCode" placeholder="請輸入關聯簡牘簡號"/>
            </el-form-item>
          </el-col>
        </el-row>


        <el-form-item label="館藏地點" prop="collectionLocation">
          <el-input v-model="form.collectionLocation" placeholder="請輸入館藏地點"/>
        </el-form-item>

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">確 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="簡牘影像上傳" :visible.sync="uploadOpen" width="500px" append-to-body>
      <el-form :form="uploadForm" label-width="90px">
        <el-form-item label="簡號">
          <el-input v-model="uploadForm.code" :disabled="true"/>
        </el-form-item>
        <el-form-item label="影像類型" prop="type">
          <el-select v-model="uploadForm.type" placeholder="請選擇影像類型" style="width: 100%" @change="getImagesInfo">
            <el-option
              v-for="dict in dict.type.bamboo_slips_image_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="影像方向" prop="direction">
          <el-radio-group v-model="uploadForm.direction" @input="getImagesInfo">
            <el-radio v-for="dict in dict.type.bamboo_slips_image_direction" :key="dict.value" :label="dict.value">{{
                dict.label
              }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="上傳文件">
          <image-upload v-model="uploadForm.url" @input="uploadFormSuccess" :limit="1"/>
        </el-form-item>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="uploadSubmitForm">確 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="簡牘信息詳情" :visible.sync="infoOpen" width="70%" v-if="infoOpen" append-to-body>
      <info :id="id" :dict="dict.type"/>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="infoOpen = false">確 定</el-button>
        <el-button @click="infoOpen = false">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="選擇標注的紅外線影像" :visible.sync="selectImgOpen" width="450px" append-to-body>
      <el-descriptions style="margin-top: 20px" :column="2" border direction="vertical"
                       :contentStyle="{'text-align': 'center'}"
                       :labelStyle="{'width': '120px', 'text-align': 'center'}">
        <el-descriptions-item v-for="item in markImages" :key="item.id" :label="item.name">
          <el-image
            class="markImageSelect"
            :src="item.url"
            @click="toMarkImage(item)"
            fit="cover"
            style="width: 100px; height: 100px"
          ></el-image>
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <el-dialog v-loading="markLoading" title="簡牘影像標注" :visible.sync="markOpen" width="90%" v-if="markOpen"
               append-to-body>
      <image-mark :image="markImage.url" :font-type="dict.type.character_pattern_font" @getMarks="getMarks"/>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="handleAddCharacter">確 定</el-button>
        <el-button @click="markOpen = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addBambooSlips,
  delBambooSlips,
  getBambooSlips,
  listBambooSlips,
  submitAuditBambooSlips,
  updateBambooSlips
} from "@/api/bambooSlips/bambooSlips";
import html2canvas from 'html2canvas'

import {
  addBambooSlipsImage,
  bambooSlipsImageMark,
  listBambooSlipsImage,
  updateBambooSlipsImage
} from "@/api/bambooSlips/bambooSlipsImage"
import {getToken} from "@/utils/auth";
import Info from "@/views/bambooSlips/bambooSlips/info.vue";
import ExportExcelModal from "@/components/ImportExcel/index.vue";
import ImageMark from "@/components/ImageMark/index.vue";
import {batchAddCharacterPattern} from "@/api/characterPattern/characterPattern";

export default {
  name: "BambooSlips",
  components: {ExportExcelModal, Info, ImageMark, html2canvas},
  dicts: ['character_pattern_font', 'bamboo_slips_form', 'bamboo_slips_type', 'bamboo_slips_general_called', 'bamboo_slips_eastern_era', 'sys_audit_status', 'bamboo_slips_figure', 'bamboo_slips_font', 'bamboo_slips_material', 'bamboo_slips_package', 'bamboo_slips_image_type', 'bamboo_slips_image_direction'],
  data() {
    return {
      markLoading: false,
      marks: [],
      selectImgOpen: false,
      markImage: {},
      markOpen: false,
      markImages: [],
      importInfoOption: {
        title: '批量信息導入',
        open: false,
        templateUrl: 'bambooSlips/bambooSlips/importExcelTemplate',
        checkUrl: 'bambooSlips/bambooSlips/checkBatchData',
        insertUrl: 'bambooSlips/bambooSlips'
      },
      importImageOption: {
        title: '批量影像導入',
        open: false,
        templateUrl: 'bambooSlipsImage/bambooSlipsImage/importExcelTemplate',
        checkUrl: 'bambooSlipsImage/bambooSlipsImage/checkBatchData',
        insertUrl: 'bambooSlipsImage/bambooSlipsImage'
      },
      uploadImgUrl: process.env.VUE_APP_BASE_API + "/common/upload",
      headers: {
        Authorization: "Bearer " + getToken(),
      },
      // 遮罩層
      loading: true,
      // 選中數組
      id: null,
      ids: [],
      // 非單個禁用
      single: true,
      // 非多個禁用
      multiple: true,
      // 显示搜索條件
      showSearch: false,
      // 總條數
      total: 0,
      // 簡牘信息錄入表格數據
      bambooSlipsList: [],
      // 彈出層標題
      title: "",
      // 是否显示彈出層
      open: false,
      // 簡牘影像上傳彈出層
      uploadOpen: false,
      infoOpen: false,
      // 發布時間時間範圍
      daterangeAuditTime: [],
      // 發布時間時間範圍
      daterangeReleaseTime: [],
      selectDatas: [],
      // 查詢參數
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        code: null,
        name: null,
        annotation: null,
        generalCalledId: null,
        relicsId: null,
        easternEra: null,
        westernEra: null,
        typeId: null,
        formId: null,
        figureId: null,
        materialId: null,
        statusScope: "1,2",
        fontId: null,
        record: null,
        packageId: null,
        associationCode: null,
        collectionLocation: null,
        relicesId: null,
        status: null,
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        createBy: null,
        createTime: null,
      },
      // 表單參數
      form: {},
      annotationTitle: ['A', 'B', 'C', 'D', 'E', 'F', 'G'],
      annotations: [{
        title: "A",
        annotation: ""
      }],
      uploadForm: {
        id: '',
        url: '',
        type: '1',
        direction: '1'
      },
      uploadFormTmp: [],
      info: {},
      importInfoOpen: false,
      // 表單校驗
      rules: {
        code: [
          {required: true, message: "簡號不能為空", trigger: "blur"}
        ],
        generalCalledId: [
          {required: true, message: "通稱不能為空", trigger: "change"}
        ],
        relics: [
          {required: true, message: "遺址不能為空", trigger: "change"}
        ],
        typeId: [
          {required: true, message: "類型不能為空", trigger: "change"}
        ],
        relicesId: [
          {required: true, message: "遺址不能為空", trigger: "blur"}
        ],
      },
      markBambooSlipsInfo: null,
      markImgSize: {
        width: 0,
        height: 0
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查詢簡牘信息錄入列表 */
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
      listBambooSlips(this.queryParams).then(response => {
        this.bambooSlipsList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按鈕
    cancel() {
      this.open = false;
      this.uploadOpen = false;
      this.uploadFormTmp = []
      this.reset();
    },
    // 表單重置
    reset() {
      this.form = {
        id: null,
        code: null,
        name: null,
        annotation: null,
        generalCalledId: null,
        relicsId: null,
        easternEraId: null,
        westernEra: null,
        typeId: null,
        formId: null,
        figureId: null,
        materialId: null,
        fontId: null,
        annotationProofreading: null,
        length: null,
        width: null,
        thickness: null,
        path: null,
        weight: null,
        record: null,
        packageId: null,
        associationCode: null,
        collectionLocation: null,
        relicesId: null,
        status: null,
        auditBy: null,
        auditTime: null,
        releaseBy: null,
        releaseTime: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        statusScope: "1,2",
        updateTime: null,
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
    /** 新增按鈕操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "錄入簡牘信息";
    },
    /** 修改按鈕操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getBambooSlips(id).then(response => {
        this.form = response.data;
        this.annotations = response.data.annotations
        this.open = true;
        this.title = "修改簡牘信息";
      });
    },
    /** 詳情按鈕操作 */
    handleInfo(row) {
      this.id = row.id
      this.infoOpen = true
    },
    /** 提交按鈕 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.annotations.forEach((a, index) => {
            if (!a.annotation) {
              this.annotations.splice(index, 1)
            }
          })
          this.form.annotations = this.annotations
          if (this.form.id != null) {
            updateBambooSlips(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addBambooSlips(this.form).then(response => {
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
      this.$modal.confirm('是否確認刪除此簡牘信息？').then(function () {
        return delBambooSlips(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("刪除成功");
      }).catch(() => {
      });
    },
    handleUpload(row) {
      this.uploadForm = {
        id: '',
        url: '',
        type: '1',
        direction: '1'
      }
      this.uploadForm.bambooSlipsId = row.id
      this.uploadForm.code = row.code
      this.getImagesInfo()
    },
    uploadFormSuccess() {
      if (this.uploadForm.id === '') {
        addBambooSlipsImage(this.uploadForm).then(res => {
          this.$message({
            message: '上傳成功',
            type: 'success'
          })
        })
      } else {
        updateBambooSlipsImage(this.uploadForm).then(res => {
          this.$message({
            message: '操作成功',
            type: 'success'
          })
        })
      }
    },
    getImagesInfo() {
      listBambooSlipsImage(this.uploadForm).then(res => {
        if (res.rows.length !== 0) {
          this.uploadForm.id = res.rows[0].id
          this.uploadForm.url = res.rows[0].url
        } else {
          this.uploadForm.id = ''
          this.uploadForm.url = ''
        }
        this.uploadOpen = true
      })
    },
    uploadSubmitForm() {
      this.uploadOpen = false
    },
    batchHandleSubmitAudit() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 1) {
            this.$message({
              message: '已保存狀態的簡牘信息方可提交審核',
              type: 'error'
            })
            throw new Error('已保存狀態的簡牘信息方可提交審核')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否將此' + this.ids.length + '條簡牘信息提交審核？').then(() => {
        submitAuditBambooSlips(this.ids.toString(), 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("提交成功");
        })
      })
    },
    batchHandleCancelSubmitAudit() {
      try {
        this.selectDatas.forEach(a => {
          if (a.status !== 2) {
            this.$message({
              message: '待審核狀態的簡牘信息方可取消提交',
              type: 'error'
            })
            throw new Error('待審核狀態的簡牘信息方可取消提交')
          }
        })
      } catch (e) {
        return;
      }
      this.$modal.confirm('是否取消提交此' + this.ids.length + '條簡牘信息？').then(() => {
        submitAuditBambooSlips(this.ids.toString(), 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    },
    handleSubmitAudit(id) {
      this.$modal.confirm('是否將此簡牘信息提交審核？').then(() => {
        submitAuditBambooSlips(id, 2).then(res => {
          this.getList();
          this.$modal.msgSuccess("提交成功");
        })
      })
    },
    handleCancelSubmitAudit(id) {
      this.$modal.confirm('是否將此簡牘信息取消提交審核？').then(() => {
        submitAuditBambooSlips(id, 1).then(res => {
          this.getList();
          this.$modal.msgSuccess("取消提交成功");
        })
      })
    },
    handleMark(row) {
      this.markBambooSlipsInfo = row;
      this.markImages = []
      listBambooSlipsImage({
        bambooSlipsId: row.id, type: 1
      }).then(res => {
        if (res.rows.length !== 0) {
          res.rows.forEach(r => {
            r.url = process.env.VUE_APP_BASE_API + r.url
          })
          this.markImages = res.rows
          this.selectImgOpen = true
        } else {
          this.$message({
            message: "該簡牘無正面影像，請上傳后再進行標注",
            type: 'error'
          })
        }
      })
    },
    toMarkImage(item) {
      this.markImage = {
        id: item.id,
        url: item.url
      }
      bambooSlipsImageMark(item.id).then(res => {
        this.selectImgOpen = false
        this.markOpen = true
      })


    },
    getMarks(e) {
      this.marks = e
    },
    handleAddCharacter() {
      this.markLoading = true
      try {
        this.marks.forEach(mark => {
          mark.markPosition = mark.position
          mark.markImgId = this.markImage.id
          mark.associationCode = this.markBambooSlipsInfo.code
          if (!mark.image || !mark.chineseCharacter || !mark.annotation) {
            this.$message({
              message: "請完善所有信息后提交"
            })
            throw new Error()
          }
        })
      } catch (e) {
        this.markLoading = false
        return
      }
      batchAddCharacterPattern({
        list: this.marks
      }).then(res => {
        this.markLoading = false
        this.$message({
          message: "字形標注操作成功",
          type: 'success'
        })
        this.markOpen = false
      })
    },
    addAnnotation() {
      if (this.annotations.length >= this.annotationTitle.length) {
        this.$message({
          message: "當前可添加釋文數量已達上限，請聯係管理員處理",
          type: 'error'
        })
        return;
      }
      this.annotations.push({
        title: this.annotationTitle[this.annotations.length],
        annotation: ""
      })
    },
    removeAnnotation(index) {
      this.annotations.splice(index, 1)
      this.annotations.forEach((a, index) => {
        a.title = this.annotationTitle[index]
      })
    }
  }
};
</script>

<style scoped>
.markImageSelect {
  border-radius: 10px;
  transition: 0.3s all;
}

.markImageSelect:hover {
  scale: 1.03
}
</style>
