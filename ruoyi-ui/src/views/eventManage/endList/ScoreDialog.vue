<template>
  <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="700px" append-to-body @closed="handleClose">
    <el-form :model="scoreForm" :rules="rules" ref="scoreForm" label-width="120px">
      <el-form-item label="事件编号">
        <span>{{ currentEvent.caseCode || currentEvent.id }}</span>
      </el-form-item>
      <el-form-item label="事件类型">
        <span>{{ caseTypeName }}</span>
      </el-form-item>
      <el-form-item label="总分">
        <span style="color: #409EFF; font-size: 18px; font-weight: bold;">{{ totalScore }} 分</span>
      </el-form-item>
      <el-form-item label="评分人" v-if="readOnly && scoreMain">
        <span>{{ scoreMain.scoreUser }}</span>
      </el-form-item>
      <el-divider></el-divider>
      <el-form-item label="评分细则" prop="scores">
        <div v-if="loadingRules" style="text-align: center; padding: 20px;">
          <i class="el-icon-loading"></i> 加载评分细则中...
        </div>
        <div v-else>
          <div v-for="group in groupedRules" :key="group.configCode" style="margin-bottom: 20px;">
            <div style="font-weight: bold; margin-bottom: 10px; color: #606266;">
              {{ group.configCode === '000' ? '公共评分细则' : '事件类型专属细则' }}
            </div>
            <el-table :data="group.rules" border size="small">
              <el-table-column label="评分项" prop="ruleName" min-width="120" />
              <el-table-column label="评分说明" prop="ruleDesc" min-width="200" show-overflow-tooltip />
              <el-table-column label="分值" width="180" align="center">
                <template slot-scope="scope">
                  <el-rate
                    v-model="scope.row.currentScore"
                    :max="5"
                    :allow-half="false"
                    :disabled="readOnly"
                    @change="handleScoreChange"
                  />
                  <span style="margin-left: 8px;">{{ scope.row.currentScore }}分</span>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
      </el-form-item>
      <el-form-item label="评分备注" prop="scoreRemark">
        <el-input v-model="scoreForm.scoreRemark" type="textarea" :rows="3" placeholder="请输入评分备注" :disabled="readOnly" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer" v-if="!readOnly">
      <el-button @click="dialogVisible = false">取 消</el-button>
      <el-button type="primary" @click="handleSubmit" :loading="submitLoading">提 交</el-button>
    </div>
    <div slot="footer" class="dialog-footer" v-else>
      <el-button @click="dialogVisible = false">关 闭</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { getScoreRules, getScoreMain, saveScore } from "@/api/system/score";
import { listBaseDict } from "@/api/common/baseDict";

export default {
  name: "ScoreDialog",
  data() {
    return {
      dialogVisible: false,
      loadingRules: false,
      submitLoading: false,
      readOnly: false,
      currentEvent: {},
      caseTypeName: '',
      caseTypeOptions: [],
      scoreMain: null,
      rules: {
        scores: [{ required: true, message: "请完成评分", trigger: "change" }]
      },
      scoreForm: {
        scores: [],
        scoreRemark: ''
      },
      allRules: []
    }
  },
  computed: {
    dialogTitle() {
      return this.readOnly ? '查看评分' : '事件评分'
    },
    totalScore() {
      if (!this.allRules || this.allRules.length === 0) return 0
      return this.allRules.reduce((sum, rule) => {
        return sum + (rule.currentScore != null ? rule.currentScore : 0)
      }, 0)
    },
    groupedRules() {
      const groups = {}
      this.allRules.forEach(rule => {
        const code = rule.configCode
        if (!groups[code]) {
          groups[code] = {
            configCode: code,
            rules: []
          }
        }
        groups[code].rules.push(rule)
      })
      return Object.values(groups)
    }
  },
  methods: {
    getCurrentEvent() {
      return this.currentEvent
    },
    open(event, readOnly = false) {
      this.currentEvent = event
      this.readOnly = readOnly
      this.dialogVisible = true
      this.loadCaseTypeOptions()
      if (readOnly) {
        this.loadSavedScore()
      } else {
        this.loadScoreRules()
      }
    },
    loadCaseTypeOptions() {
      listBaseDict({ dictType: 'case_type', pageNum: 1, pageSize: 999 }).then(response => {
        this.caseTypeOptions = response.rows || []
        const caseType = this.currentEvent.caseType
        const dict = this.caseTypeOptions.find(item => item.dictCode === caseType)
        this.caseTypeName = dict ? dict.dictName : caseType
      })
    },
    handleClose() {
      this.scoreForm.scoreRemark = ''
      this.allRules = []
      this.readOnly = false
      this.scoreMain = null
    },
    loadScoreRules() {
      this.loadingRules = true
      const caseType = this.currentEvent.caseType
      getScoreRules(caseType).then(response => {
        this.allRules = response.data || []
        this.allRules.forEach(rule => {
          this.$set(rule, 'currentScore', 0)
        })
        this.loadingRules = false
      }).catch(() => {
        this.loadingRules = false
        this.$modal.msgError("加载评分细则失败")
      })
    },
    loadSavedScore() {
      this.loadingRules = true
      const eventId = String(this.currentEvent.id)
      Promise.all([
        getScoreMain(eventId),
        getScoreRules(this.currentEvent.caseType)
      ]).then(responses => {
        this.scoreMain = responses[0].data
        this.scoreForm.scoreRemark = this.scoreMain ? this.scoreMain.scoreRemark : ''
        const savedItems = this.scoreMain ? (this.scoreMain.items || []) : []
        this.allRules = responses[1].data || []
        const self = this
        this.allRules.forEach(rule => {
          const savedItem = savedItems.find(item => item.ruleId === rule.id)
          this.$set(rule, 'currentScore', savedItem ? savedItem.score : 0)
        })
        this.loadingRules = false
      }).catch(() => {
        this.loadingRules = false
        this.$modal.msgError("加载评分数据失败")
      })
    },
    handleScoreChange() {
      this.$forceUpdate()
    },
    handleSubmit() {
      this.submitLoading = true
      const configCode = this.currentEvent.caseType
      const submitData = {
        eventId: String(this.currentEvent.id),
        caseType: configCode,
        configCode: configCode,
        totalScore: this.totalScore,
        scoreUser: this.$store.state.user.name || this.$store.state.user.nickName || '系统用户',
        scoreRemark: this.scoreForm.scoreRemark,
        scores: this.allRules.map(rule => ({
          ruleId: rule.id,
          score: rule.currentScore != null ? rule.currentScore : 0
        }))
      }
      saveScore(submitData).then(response => {
        this.$modal.msgSuccess("评分保存成功")
        this.dialogVisible = false
        this.$emit('ok')
      }).catch(error => {
        this.$modal.msgError("评分保存失败: " + (error.msg || error.message || '未知错误'))
      }).finally(() => {
        this.submitLoading = false
      })
    }
  }
}
</script>

<style scoped>
.el-rate {
  margin-top: 8px;
}
</style>
