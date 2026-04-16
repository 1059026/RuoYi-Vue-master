<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="方案名称" prop="configName">
        <el-input
          v-model="queryParams.configName"
          placeholder="请输入方案名称"
          clearable
          style="width: 200px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="方案编码" prop="configCode">
        <el-input
          v-model="queryParams.configCode"
          placeholder="请输入方案编码"
          clearable
          style="width: 200px"
          @keyup.enter.native="handleQuery"
        />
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
          v-hasPermi="['schemeManage:schemeList:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['schemeManage:schemeList:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['schemeManage:schemeList:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['schemeManage:schemeList:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="configurationList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="方案编码" align="center" prop="configCode" width="120" />
      <el-table-column label="方案名称" align="center" prop="configName" :show-overflow-tooltip="true" />
      <el-table-column label="适配事件类型" align="center" prop="adaptedCase" :formatter="caseTypeFormatter" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleDetail(scope.row)"
            v-hasPermi="['schemeManage:schemeList:query']"
          >详情</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['schemeManage:schemeList:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['schemeManage:schemeList:remove']"
          >删除</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-s-order"
            @click="handleScoreRule(scope.row)"
            v-hasPermi="['schemeManage:schemeList:query']"
          >评分细则</el-button>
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

    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="110px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="方案编码" prop="configCode">
              <el-input v-model="form.configCode" placeholder="请输入方案编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="方案名称" prop="configName">
              <el-input v-model="form.configName" placeholder="请输入方案名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="适配事件类型" prop="adaptedCase">
              <el-select v-model="form.adaptedCase" multiple placeholder="请选择适配事件类型" style="width: 100%">
                <el-option
                  v-for="item in caseTypeOptions"
                  :key="item.dictCode"
                  :label="item.dictName"
                  :value="item.dictCode"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="匹配物资类型" prop="thingsTypes">
              <el-select v-model="form.thingsTypes" multiple placeholder="请选择匹配物资类型" style="width: 100%">
                <el-option
                  v-for="item in thingsTypeOptions"
                  :key="item.dictCode"
                  :label="item.dictName"
                  :value="item.dictCode"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="应急处置建议" prop="emergencySuggestion">
          <el-input v-model="form.emergencySuggestion" type="textarea" :rows="4" placeholder="请输入应急处置建议" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="方案详情" :visible.sync="detailOpen" width="700px" append-to-body>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="方案编码">{{ detailData.configCode }}</el-descriptions-item>
        <el-descriptions-item label="方案名称">{{ detailData.configName }}</el-descriptions-item>
        <el-descriptions-item label="适配事件类型">{{ caseTypeFormatter(detailData) }}</el-descriptions-item>
        <el-descriptions-item label="匹配物资类型">{{ thingsTypeFormatter(detailData) }}</el-descriptions-item>
        <el-descriptions-item label="排序值">{{ detailData.sort }}</el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ parseTime(detailData.createTime) }}</el-descriptions-item>
        <el-descriptions-item label="应急处置建议" :span="2">{{ detailData.emergencySuggestion }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ detailData.remark }}</el-descriptions-item>
      </el-descriptions>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailOpen = false">关 闭</el-button>
      </div>
    </el-dialog>

    <el-dialog :title="scoreRuleTitle" :visible.sync="scoreRuleOpen" width="900px" append-to-body>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="handleScoreRuleAdd"
            v-hasPermi="['schemeManage:schemeList:edit']"
          >新增</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="danger"
            plain
            icon="el-icon-delete"
            size="mini"
            :disabled="scoreRuleMultiple"
            @click="handleScoreRuleDelete"
            v-hasPermi="['schemeManage:schemeList:edit']"
          >删除</el-button>
        </el-col>
      </el-row>
      <el-table v-loading="scoreRuleLoading" :data="scoreRuleList" @selection-change="handleScoreRuleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="评分细则名称" align="center" prop="ruleName" />
        <el-table-column label="评分细则说明" align="center" prop="ruleDesc" :show-overflow-tooltip="true" />
        <el-table-column label="默认分值" align="center" prop="defaultScore" width="100" />
        <el-table-column label="排序号" align="center" prop="sortNum" width="100" />
        <el-table-column label="操作" align="center" width="150" class-name="small-padding fixed-width">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleScoreRuleUpdate(scope.row)"
              v-hasPermi="['schemeManage:schemeList:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleScoreRuleDelete(scope.row)"
              v-hasPermi="['schemeManage:schemeList:edit']"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div slot="footer" class="dialog-footer">
        <el-button @click="scoreRuleOpen = false">关 闭</el-button>
      </div>
    </el-dialog>

    <el-dialog :title="scoreRuleFormTitle" :visible.sync="scoreRuleFormOpen" width="600px" append-to-body>
      <el-form ref="scoreRuleForm" :model="scoreRuleForm" :rules="scoreRuleRules" label-width="110px">
        <el-form-item label="所属预案">
          <el-input :value="getConfigName(currentConfigCode)" disabled />
        </el-form-item>
        <el-form-item label="评分细则名称" prop="ruleName">
          <el-input v-model="scoreRuleForm.ruleName" placeholder="请输入评分细则名称" />
        </el-form-item>
        <el-form-item label="评分细则说明" prop="ruleDesc">
          <el-input v-model="scoreRuleForm.ruleDesc" type="textarea" :rows="3" placeholder="请输入评分细则说明" />
        </el-form-item>
        <el-form-item label="排序号" prop="sortNum">
          <el-input-number v-model="scoreRuleForm.sortNum" controls-position="right" :min="1" style="width: 100%" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitScoreRuleForm">确 定</el-button>
        <el-button @click="cancelScoreRuleForm">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listConfiguration, getConfiguration, addConfiguration, updateConfiguration, delConfiguration } from "@/api/schemeManage/configuration"
import { listScoreRule, getScoreRule, addScoreRule, updateScoreRule, delScoreRule } from "@/api/schemeManage/scoreRule"
import { listBaseDict } from "@/api/common/baseDict"

export default {
  name: "SchemeList",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      configurationList: [],
      title: "",
      open: false,
      detailOpen: false,
      detailData: {},
      caseTypeOptions: [],
      thingsTypeOptions: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        configName: undefined,
        configCode: undefined
      },
      form: {},
      rules: {
        configCode: [
          { required: true, message: "方案编码不能为空", trigger: "blur" }
        ],
        configName: [
          { required: true, message: "方案名称不能为空", trigger: "blur" }
        ]
      },
      scoreRuleOpen: false,
      scoreRuleTitle: "",
      scoreRuleLoading: true,
      scoreRuleList: [],
      scoreRuleIds: [],
      scoreRuleMultiple: true,
      scoreRuleFormOpen: false,
      scoreRuleFormTitle: "",
      scoreRuleForm: {},
      scoreRuleRules: {
        ruleName: [
          { required: true, message: "评分细则名称不能为空", trigger: "blur" }
        ],
        sortNum: [
          { required: true, message: "排序号不能为空", trigger: "blur" }
        ]
      }
    }
  },
  created() {
    this.getList()
    this.getDictList()
  },
  methods: {
    getList() {
      this.loading = true
      listConfiguration(this.queryParams).then(response => {
        this.configurationList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getDictList() {
      listBaseDict({ dictType: 'case_type', pageNum: 1, pageSize: 999 }).then(response => {
        this.caseTypeOptions = response.rows
      })
      listBaseDict({ dictType: 'things_type', pageNum: 1, pageSize: 999 }).then(response => {
        this.thingsTypeOptions = response.rows
      })
    },
    caseTypeFormatter(row) {
      if (!row.adaptedCase) return ''
      const codes = row.adaptedCase.split(',')
      const names = codes.map(code => {
        const item = this.caseTypeOptions.find(opt => opt.dictCode === code)
        return item ? item.dictName : code
      })
      return names.join(',')
    },
    thingsTypeFormatter(row) {
      if (!row.thingsTypes) return ''
      const codes = row.thingsTypes.split(',')
      const names = codes.map(code => {
        const item = this.thingsTypeOptions.find(opt => opt.dictCode === code)
        return item ? item.dictName : code
      })
      return names.join(',')
    },
    getConfigName(configCode) {
      const item = this.configurationList.find(opt => opt.configCode === configCode)
      return item ? item.configName : configCode
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        id: undefined,
        configCode: undefined,
        adaptedCase: undefined,
        configName: undefined,
        thingsTypes: undefined,
        thingsTypeNames: undefined,
        emergencySuggestion: undefined,
        sort: 0,
        remark: undefined
      }
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        configName: undefined,
        configCode: undefined
      }
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加方案"
    },
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getConfiguration(id).then(response => {
        this.form = response.data
        if (this.form.adaptedCase && typeof this.form.adaptedCase === 'string') {
          this.form.adaptedCase = this.form.adaptedCase.split(',')
        }
        if (this.form.thingsTypes && typeof this.form.thingsTypes === 'string') {
          this.form.thingsTypes = this.form.thingsTypes.split(',')
        }
        this.open = true
        this.title = "修改方案"
      })
    },
    handleDetail(row) {
      this.detailData = row
      this.detailOpen = true
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          const submitData = { ...this.form }
          if (Array.isArray(submitData.adaptedCase)) {
            submitData.adaptedCase = submitData.adaptedCase.join(',')
          }
          if (Array.isArray(submitData.thingsTypes)) {
            submitData.thingsTypes = submitData.thingsTypes.join(',')
          }
          if (submitData.id !== undefined) {
            updateConfiguration(submitData).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addConfiguration(submitData).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除方案编号为"' + ids + '"的数据项？').then(() => {
        return delConfiguration(typeof ids === 'object' ? ids : [ids])
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('system/configuration/export', {
        ...this.queryParams
      }, `scheme_${new Date().getTime()}.xlsx`)
    },
    handleScoreRule(row) {
      this.scoreRuleOpen = true
      this.scoreRuleTitle = "评分细则管理 - " + row.configName + " (" + row.configCode + ")"
      this.currentConfigCode = row.configCode
      this.getScoreRuleList()
    },
    getScoreRuleList() {
      this.scoreRuleLoading = true
      listScoreRule({ configCode: this.currentConfigCode }).then(response => {
        this.scoreRuleList = response.rows
        this.scoreRuleLoading = false
      })
    },
    handleScoreRuleSelectionChange(selection) {
      this.scoreRuleIds = selection.map(item => item.id)
      this.scoreRuleMultiple = !selection.length
    },
    handleScoreRuleAdd() {
      this.scoreRuleForm = {
        id: undefined,
        configCode: this.currentConfigCode,
        ruleName: undefined,
        ruleDesc: undefined,
        sortNum: 1
      }
      this.scoreRuleFormOpen = true
      this.scoreRuleFormTitle = "添加评分细则"
    },
    handleScoreRuleUpdate(row) {
      this.scoreRuleForm = {
        id: row.id,
        configCode: row.configCode,
        ruleName: row.ruleName,
        ruleDesc: row.ruleDesc,
        sortNum: row.sortNum
      }
      this.scoreRuleFormOpen = true
      this.scoreRuleFormTitle = "修改评分细则"
    },
    submitScoreRuleForm() {
      this.$refs["scoreRuleForm"].validate(valid => {
        if (valid) {
          if (this.scoreRuleForm.id !== undefined) {
            updateScoreRule(this.scoreRuleForm).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.scoreRuleFormOpen = false
              this.getScoreRuleList()
            })
          } else {
            addScoreRule(this.scoreRuleForm).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.scoreRuleFormOpen = false
              this.getScoreRuleList()
            })
          }
        }
      })
    },
    cancelScoreRuleForm() {
      this.scoreRuleFormOpen = false
    },
    handleScoreRuleDelete(row) {
      const ids = row.id || this.scoreRuleIds
      this.$modal.confirm('是否确认删除选中的评分细则？').then(() => {
        return delScoreRule(typeof ids === 'object' ? ids : [ids])
      }).then(() => {
        this.getScoreRuleList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    }
  }
}
</script>