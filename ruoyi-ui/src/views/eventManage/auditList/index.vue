<template>
  <div class="app-container">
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
      <el-table-column label="任务名称" align="center" prop="node_type">
        <template slot-scope="scope">
          <el-tag>{{ getTaskName(scope.row.node_type) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="事件类别" align="center" prop="case_type" :formatter="caseTypeFormatter" />
      <el-table-column label="事件级别" align="center" prop="case_level" :formatter="caseLevelFormatter" />
      <el-table-column label="事件来源" width="200" align="center" prop="case_source" />
      <el-table-column label="事发时间" align="center" prop="case_time" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.case_time, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="事发地点" width="200" align="center" prop="case_location" />
      <el-table-column label="归属部门名称" width="200" align="center" prop="dept_name" />
      <el-table-column label="归属区划名称" align="center" prop="area_name" />
      <el-table-column label="上报人姓名" align="center" prop="reporter_name" />
      <el-table-column label="上报人电话" align="center" prop="reporter_phone" />
      <el-table-column label="任务接收时间" align="center" prop="task_create_time" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.task_create_time) }}</span>
        </template>
      </el-table-column>
      
      <el-table-column label="操作" fixed="right" width="150" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleAudit(scope.row)"
            v-hasPermi="['eventManage:auditList:list']"
          >处理</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleViewProgress(scope.row)"
            v-hasPermi="['eventManage:auditList:list']"
          >进度</el-button>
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

    <!-- 审批对话框 -->
    <el-dialog title="任务处理" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" label-width="80px">
        <el-form-item label="处理结果">
          <el-radio-group v-model="form.result" :disabled="submitLoading">
            <el-radio label="pass">通过</el-radio>
            <el-radio label="reject">拒绝</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="处理意见">
          <el-input type="textarea" v-model="form.comment" placeholder="请输入处理意见" :disabled="submitLoading" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" :loading="submitLoading" :disabled="submitLoading" @click="submitAudit">确 定</el-button>
        <el-button :disabled="submitLoading" @click="open = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listBaseDict } from "@/api/common/baseDict"
import { executeTask } from "@/api/overflow/workflowInstance"
import { listMyPendingTasks } from "@/api/overflow/taskInstance"
import { addRecordNode } from "@/api/overflow/caseRecord"

export default {
  name: "AuditList",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 待办任务列表数据
      taskList: [],
      // 是否显示弹出层
      open: false,
      submitLoading: false,
      // 字典选项
      caseTypeOptions: [],
      caseLevelOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        caseType: null,
        caseLevel: null,
        caseTime: null,
        reporterName: null
      },
      // 表单参数
      form: {
        taskId: null,
        result: 'pass',
        comment: ''
      },
      // 任务名称映射
      nodeTypeMap: {
        'approval': '审批',
        'instruction': '指令下达',
        'notification': '通知',
        'feedback': '反馈',
        'timer': '定时任务'
      }
    }
  },
  created() {
    this.getList()
    this.getDictList()
  },
  methods: {
    // 获取字典列表
    getDictList() {
      // 获取事件类别字典
      listBaseDict({ dictType: 'case_type', pageNum: 1, pageSize: 999 }).then(response => {
        this.caseTypeOptions = response.rows;
      });
      // 获取事件级别字典
      listBaseDict({ dictType: 'case_level', pageNum: 1, pageSize: 999 }).then(response => {
        this.caseLevelOptions = response.rows;
      });
    },
    /** 查询待办任务列表 */
    getList() {
      this.loading = true
      listMyPendingTasks(this.queryParams).then(response => {
        this.taskList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    /** 处理按钮操作 */
    handleAudit(row) {
      this.form = {
        taskId: row.task_id,
        caseId: row.case_id,
        result: 'pass',
        comment: ''
      }
      this.open = true
    },
    /** 提交审批 */
    submitAudit() {
      if (!this.form.taskId) return;
      if (this.submitLoading) return;
      this.submitLoading = true;
      
      const data = {
        result: this.form.result,
        comment: this.form.comment
      };
      
      executeTask(this.form.taskId, data).then(() => {
        this.$modal.msgSuccess("处理成功");
        this.open = false;
        
        // 进行事件操作记录
        const operator = this.$store.state.user.name || '未知用户';
        const actionStr = this.form.result === 'pass' ? '通过' : '拒绝';
        const commentStr = this.form.comment ? this.form.comment : '无';
        const content = `${operator}审批完${actionStr}：${commentStr}`;
        
        addRecordNode({
          caseId: this.form.caseId,
          handleContent: content,
          operator: operator
        }).then(() => {
          this.getList();
        }).catch(() => {
          // 记录失败也刷新列表
          this.getList();
        });
        
      }).catch(err => {
        const msg = err && (err.msg || err.message)
        this.$modal.msgError("处理失败：" + (msg || "未知错误"))
      }).finally(() => {
        this.submitLoading = false;
      })
    },
    /** 查看任务执行进度 */
    handleViewProgress(row) {
      this.$router.push('/overflow/flowProgress/' + row.instance_id);
    },
    // 事件类别字典翻译
    caseTypeFormatter(row, column) {
      const dictCode = row.case_type;
      const dict = this.caseTypeOptions.find(item => item.dictCode === dictCode);
      return dict ? dict.dictName : dictCode;
    },
    // 事件级别字典翻译
    caseLevelFormatter(row, column) {
      const dictCode = row.case_level;
      const dict = this.caseLevelOptions.find(item => item.dictCode === dictCode);
      return dict ? dict.dictName : dictCode;
    },
    // 获取任务名称
    getTaskName(nodeType) {
      return this.nodeTypeMap[nodeType] || nodeType;
    }
  }
}
</script>
