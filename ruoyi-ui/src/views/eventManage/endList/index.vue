<template>
  <div class="app-container">
    <!-- ... (搜索表单和表格部分保持不变) ... -->
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="事件类别" prop="caseType">
        <el-select v-model="queryParams.caseType" placeholder="请选择事件类别" clearable @change="handleQuery">
          <el-option
            v-for="item in caseTypeOptions"
            :key="item.dictCode"
            :label="item.dictName"
            :value="item.dictCode"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="事件级别" prop="caseLevel">
        <el-select v-model="queryParams.caseLevel" placeholder="请选择事件级别" clearable @change="handleQuery">
          <el-option
            v-for="item in caseLevelOptions"
            :key="item.dictCode"
            :label="item.dictName"
            :value="item.dictCode"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="事发时间" prop="caseTime">
        <el-date-picker clearable
          v-model="queryParams.caseTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择事发时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="上报人姓名" prop="reporterName">
        <el-input
          v-model="queryParams.reporterName"
          placeholder="请输入上报人姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="taskList">
      <el-table-column label="事件类别" align="center" prop="caseType" :formatter="caseTypeFormatter" />
      <el-table-column label="事件级别" align="center" prop="caseLevel" :formatter="caseLevelFormatter" />
      <el-table-column label="事件来源" width="200" align="center" prop="caseSource" />
      <el-table-column label="事发时间" align="center" prop="caseTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.caseTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="事发地点" width="200" align="center" prop="caseLocation" />
      <el-table-column label="归属部门名称" width="200" align="center" prop="deptName" />
      <el-table-column label="归属区划名称" align="center" prop="areaName" />
      <el-table-column label="上报人姓名" align="center" prop="reporterName" />
      <el-table-column label="上报人电话" align="center" prop="reporterPhone" />
      <el-table-column label="任务接收时间" align="center" prop="task_create_time" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.taskCreateTime) }}</span>
        </template>
      </el-table-column>
      
      <el-table-column label="操作" fixed="right" width="300" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-s-promotion"
            @click="handlePublish(scope.row)"
            v-if="scope.row.finishPublish != 1"
          >信息发布</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleViewDisposal(scope.row)"
          >查看处置过程</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleGenerateReport(scope.row)"
          >生成总结汇报</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-star"
            @click="handleScore(scope.row)"
            v-if="!scope.row.hasScore"
          >评分</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleViewScore(scope.row)"
            v-else
          >查看评分</el-button>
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
    <publish-dialog ref="publishDialog" :event-id="currentEventId" @ok="handlePublishOk" />
    <score-dialog ref="scoreDialog" @ok="handleScoreOk" />
    
    <!-- 处置过程弹窗 -->
    <el-dialog title="处置过程记录" :visible.sync="disposalOpen" width="800px" append-to-body>
      <el-timeline v-loading="disposalLoading">
        <el-timeline-item
          v-for="(activity, index) in disposalList"
          :key="index"
          :timestamp="activity.handleTime"
          placement="top"
        >
          <el-card>
            <h4>{{ activity.handleContent }}</h4>
            <p>
              <i class="el-icon-user"></i> 操作人：{{ activity.operator || '系统自动' }}
              <span v-if="activity.durationDesc!='-'" style="margin-left: 15px; color: #E6A23C;">
                <i class="el-icon-time"></i> 耗时：{{ activity.durationDesc }}
              </span>
            </p>
          </el-card>
        </el-timeline-item>
        <el-empty v-if="disposalList.length === 0" description="暂无处置过程记录"></el-empty>
      </el-timeline>
      <div slot="footer" class="dialog-footer">
        <el-button @click="disposalOpen = false">关 闭</el-button>
      </div>
    </el-dialog>

    <!-- AI报告预览与下载弹窗 -->
    <el-dialog title="AI生成的总结汇报" :visible.sync="reportDialogVisible" width="80%" append-to-body>
      <div 
        v-loading="reportLoading" 
        :element-loading-text="loadingText"
        element-loading-spinner="el-icon-loading"
        element-loading-background="rgba(255, 255, 255, 0.8)"
      >
        <div 
          v-if="!reportLoading" 
          v-html="renderedReport"
          style="border: 1px solid #DCDFE6; padding: 15px; border-radius: 4px; min-height: 400px; max-height: 60vh; overflow-y: auto;"
        ></div>
        <div v-else style="min-height: 400px; display: flex; align-items: center; justify-content: center;">
          <!-- 在加载时显示一个空的div，让loading效果居中 -->
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="reportDialogVisible = false">关 闭</el-button>
        <el-button type="primary" @click="downloadReportAsWord" :disabled="reportLoading">下载Word文档</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
// ... (导入部分保持不变)
import { listBaseDict } from "@/api/common/baseDict";
import { executeByEventId } from "@/api/overflow/workflowInstance";
import { listToday } from "@/api/case/index";
import { listCaseRecordByCaseId } from "@/api/endList/index";
import { generateReport } from "@/api/overflow/caseRecord";
import { getScoreMain } from "@/api/system/score";
import PublishDialog from './PublishDialog.vue';
import ScoreDialog from './ScoreDialog.vue';
import { marked } from 'marked';
import htmlToDocx from 'html-to-docx';
import { saveAs } from 'file-saver';

export default {
  name: "AuditList",
  components: { PublishDialog, ScoreDialog },
  data() {
    return {
      // ... (其他data属性)
      reportDialogVisible: false,
      reportContent: '',
      renderedReport: '',
      reportLoading: false,
      loadingText: '正在连接AI大模型，请稍候...',
      loadingInterval: null, 
      currentRow: null, 
      // ... (其他data属性)
      loading: true,
      showSearch: true,
      total: 0,
      taskList: [],
      submitLoading: false,
      caseTypeOptions: [],
      caseLevelOptions: [],
      currentEventId: null,
      disposalOpen: false,
      disposalLoading: false,
      disposalList: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        caseStatus:3,
        caseType: null,
        caseLevel: null,
        caseTime: null,
        reporterName: null
      },
      form: {
        taskId: null,
        result: 'pass',
        comment: ''
      },
      nodeTypeMap: {
        'approval': '审批',
        'instruction': '指令下达',
        'notification': '通知',
        'feedback': '反馈',
        'timer': '定时任务'
      }
    };
  },
  beforeDestroy() {
    if (this.loadingInterval) {
      clearInterval(this.loadingInterval);
    }
  },
  created() {
    this.getList();
    this.getDictList();
  },
  methods: {
    // ... (其他methods)
    async handleGenerateReport(row) {
      this.reportDialogVisible = true;
      this.reportLoading = true;
      this.currentRow = row; // 存储当前行数据

      const loadingTexts = [
        "正在连接AI大模型，请稍候...",
        "AI正在分析事件数据和处置过程...",
        "AI正在组织报告结构，构建大纲...",
        "AI已完成分析，正在奋笔疾书撰写报告...",
        "报告即将完成，正在进行最后的润色和校对..."
      ];
      let textIndex = 0;
      this.loadingText = loadingTexts[textIndex];
      this.loadingInterval = setInterval(() => {
        if (textIndex < loadingTexts.length - 1) {
          textIndex++;
          this.loadingText = loadingTexts[textIndex];
        }
      }, 5000); // 每5秒切换一次文本

      try {
        const disposalRes = await listCaseRecordByCaseId(row.id);
        const disposalProcess = disposalRes.data || [];
        const requestData = {
          eventData: row,
          disposalProcess: disposalProcess
        };
        const reportRes = await generateReport(requestData);
        this.reportContent = reportRes.data;
        this.renderedReport = marked(this.reportContent);

        // 静默调用工作流接口
        try {
          await executeByEventId(row.id);
        } catch (workflowError) {
          console.error("工作流接口调用失败: ", workflowError);
          // 此处不向用户显示错误，仅在控制台记录
        }

      } catch (err) {
        this.renderedReport = `<h3>生成失败</h3><p>${err.msg || '未知错误'}</p>`;
      } finally {
        clearInterval(this.loadingInterval);
        this.loadingInterval = null;
        this.reportLoading = false;
      }
    },

    async downloadReportAsWord() {
      if (!this.reportContent || this.reportLoading) {
        this.$modal.msgError("报告正在生成中或内容为空，无法下载");
        return;
      }
      const htmlString = `<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><title>应急处置总结汇报</title></head><body>${this.renderedReport}</body></html>`;
      const fileBuffer = await htmlToDocx(htmlString, null, {
        table: { row: { cantSplit: true } },
        footer: true,
        pageNumber: true,
      });
      saveAs(fileBuffer, `应急处置总结汇报-${this.currentRow.id}.docx`);
    },
    // ... (其他methods)
    getDictList() {
      listBaseDict({ dictType: 'case_type', pageNum: 1, pageSize: 999 }).then(response => {
        this.caseTypeOptions = response.rows;
      });
      listBaseDict({ dictType: 'case_level', pageNum: 1, pageSize: 999 }).then(response => {
        this.caseLevelOptions = response.rows;
      });
    },
    getList() {
      this.loading = true;
      listToday(this.queryParams).then(response => {
        this.taskList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // handleAudit(row) {
    //   this.form = {
    //     taskId: row.task_id,
    //     result: 'pass',
    //     comment: ''
    //   };
    //   this.open = true;
    // },
    // submitAudit() {
    //   if (!this.form.taskId) return;
    //   if (this.submitLoading) return;
    //   this.submitLoading = true;
    //   const data = {
    //     result: this.form.result,
    //     comment: this.form.comment
    //   };
    //   executeTask(this.form.taskId, data).then(() => {
    //     this.$modal.msgSuccess("处理成功");
    //     this.open = false;
    //     this.getList();
    //   }).catch(err => {
    //     const msg = err && (err.msg || err.message);
    //     this.$modal.msgError("处理失败：" + (msg || "未知错误"));
    //   }).finally(() => {
    //     this.submitLoading = false;
    //   });
    // },
    handleViewProgress(row) {
      this.$router.push('/overflow/flowProgress/' + row.instance_id);
    },
    caseTypeFormatter(row, column) {
      const dictCode = row.caseType;
      const dict = this.caseTypeOptions.find(item => item.dictCode === dictCode);
      return dict ? dict.dictName : dictCode;
    },
    caseLevelFormatter(row, column) {
      const dictCode = row.caseLevel;
      const dict = this.caseLevelOptions.find(item => item.dictCode === dictCode);
      return dict ? dict.dictName : dictCode;
    },
    handlePublish(row) {
      this.currentEventId = row.id;
      this.$refs.publishDialog.open();
    },
    handlePublishOk() {
      this.getList();
    },
    handleViewDisposal(row) {
      this.disposalOpen = true;
      this.disposalLoading = true;
      listCaseRecordByCaseId(row.id).then(response => {
        this.disposalList = response.data || [];
        this.disposalLoading = false;
      }).catch(() => {
        this.disposalLoading = false;
      });
    },
    handleScore(row) {
      getScoreMain(String(row.id)).then(response => {
        if (response.data) {
          this.$refs.scoreDialog.open(row, true);
        } else {
          this.$refs.scoreDialog.open(row, false);
        }
      }).catch(() => {
        this.$refs.scoreDialog.open(row, false);
      });
    },
    handleViewScore(row) {
      this.$refs.scoreDialog.open(row, true);
    },
    handleScoreOk() {
      const row = this.$refs.scoreDialog.getCurrentEvent()
      if (row) {
        const idx = this.taskList.findIndex(item => item.id === row.id)
        if (idx !== -1) {
          this.taskList[idx].hasScore = true
        }
      }
      this.getList();
    }
  }
};
</script>
