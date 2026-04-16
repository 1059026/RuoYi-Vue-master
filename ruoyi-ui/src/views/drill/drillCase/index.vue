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
      <el-form-item label="事件状态" prop="caseStatus">
        <el-select v-model="queryParams.caseStatus" placeholder="请选择事件状态" clearable @change="handleQuery">
          <el-option
            v-for="item in caseStatusOptions"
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
      <el-form-item label="事发地点" prop="caseLocation">
        <el-input
          v-model="queryParams.caseLocation"
          placeholder="请输入事发地点"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="上报人姓名" prop="reporterName">
        <el-input
          v-model="queryParams.reporterName"
          placeholder="请输入上报人姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="上报时间" prop="receiveTime">
        <el-date-picker clearable
          v-model="queryParams.receiveTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择上报时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="接案人姓名" prop="receiveOfficerName">
        <el-input
          v-model="queryParams.receiveOfficerName"
          placeholder="请输入接案人姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="处置时间" prop="handleTime">
        <el-date-picker clearable
          v-model="queryParams.handleTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择处置时间">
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
          v-hasPermi="['drill:drillCase:list']"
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
          v-hasPermi="['drill:drillCase:list']"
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
          v-hasPermi="['drill:drillCase:remove']"
        >删除</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="todayList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="事件类别" align="center" prop="caseType" :formatter="caseTypeFormatter" />
      <el-table-column label="事件状态" align="center" prop="caseStatus" :formatter="caseStatusFormatter" />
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
      <el-table-column label="上报人身份证号" align="center" prop="reporterIdcard" />
      <el-table-column label="上报人电话" align="center" prop="reporterPhone" />
      <el-table-column label="上报时间" align="center" prop="receiveTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.receiveTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="接案人姓名" align="center" prop="receiveOfficerName" />
      <el-table-column label="接案人工号" align="center" prop="receiveOfficerCode" />
      <el-table-column label="接案部门编码" align="center" prop="receiveDeptCode" />
      <el-table-column label="接案部门名称" align="center" prop="receiveDeptName" />
      <el-table-column label="处置时间" align="center" prop="handleTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.handleTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="处置部门编码" align="center" prop="handleDeptCode" />
      <el-table-column label="处置部门名称" align="center" prop="handleDeptName" />
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="操作" fixed="right" width="200" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-video-play"
            v-if="scope.row.caseStatus == '1'"
            :loading="startWorkflowLoadingId === scope.row.id"
            :disabled="startWorkflowLoadingId === scope.row.id"
            @click="handleStartWorkflow(scope.row)"
          >启动</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            v-if="scope.row.caseStatus == '2' || scope.row.caseStatus == '3'"
            @click="handleViewProgress(scope.row)"
          >进度</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['drill:drillCase:list']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['drill:drillCase:list']"
          >删除</el-button>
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
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="事件类别" prop="caseType">
              <el-select v-model="form.caseType" placeholder="请选择事件类别">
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
            <el-form-item label="事件级别" prop="caseLevel">
              <el-select v-model="form.caseLevel" placeholder="请选择事件级别">
                <el-option
                  v-for="item in caseLevelOptions"
                  :key="item.dictCode"
                  :label="item.dictName"
                  :value="item.dictCode"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="事件状态" prop="caseStatus">
              <el-select v-model="form.caseStatus" placeholder="请选择事件状态">
                <el-option
                  v-for="item in caseStatusOptions"
                  :key="item.dictCode"
                  :label="item.dictName"
                  :value="item.dictCode"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="事件来源" prop="caseSource">
              <el-input v-model="form.caseSource" placeholder="请输入事件来源" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="事发时间" prop="caseTime">
              <el-date-picker clearable
                v-model="form.caseTime"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择事发时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="事发地点" prop="caseLocation">
              <el-input v-model="form.caseLocation" placeholder="请输入事发地点" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="案件详情" prop="caseDetail">
              <el-input v-model="form.caseDetail" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="反馈内容" prop="feedbackDetail">
              <el-input v-model="form.feedbackDetail" type="textarea" placeholder="请输入内容" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="归属部门编码" prop="deptCode">
              <el-input v-model="form.deptCode" placeholder="请输入归属部门编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="归属部门名称" prop="deptName">
              <el-input v-model="form.deptName" placeholder="请输入归属部门名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="归属区划编码" prop="areaCode">
              <el-input v-model="form.areaCode" placeholder="请输入归属区划编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="归属区划名称" prop="areaName">
              <el-input v-model="form.areaName" placeholder="请输入归属区划名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="上报人姓名" prop="reporterName">
              <el-input v-model="form.reporterName" placeholder="请输入上报人姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="上报人身份证号" prop="reporterIdcard">
              <el-input v-model="form.reporterIdcard" placeholder="请输入上报人身份证号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="上报人电话" prop="reporterPhone">
              <el-input v-model="form.reporterPhone" placeholder="请输入上报人电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="上报时间" prop="receiveTime">
              <el-date-picker clearable
                v-model="form.receiveTime"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择上报时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="接案人姓名" prop="receiveOfficerName">
              <el-input v-model="form.receiveOfficerName" placeholder="请输入接案人姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="接案人工号" prop="receiveOfficerCode">
              <el-input v-model="form.receiveOfficerCode" placeholder="请输入接案人工号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="接案部门名称" prop="receiveDeptName">
              <el-input v-model="form.receiveDeptName" placeholder="请输入接案部门名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="处置时间" prop="handleTime">
              <el-date-picker clearable
                v-model="form.handleTime"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择处置时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="处置部门名称" prop="handleDeptName">
              <el-input v-model="form.handleDeptName" placeholder="请输入处置部门名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listToday, getToday, delToday, addToday, updateToday } from "@/api/case/index"
import { listBaseDict } from "@/api/common/baseDict"
import { getWorkflowByType } from "@/api/overflow/workflow"
import { startWorkflow, executeTask, listWorkflowInstance } from "@/api/overflow/workflowInstance"
import { listTaskInstance } from "@/api/overflow/taskInstance"
import { addRecordNode } from "@/api/overflow/caseRecord"

export default {
  name: "DrillCase",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      todayList: [],
      title: "",
      open: false,
      caseTypeOptions: [],
      caseStatusOptions: [],
      caseLevelOptions: [],
      startWorkflowLoadingId: null,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        caseCode: null,
        caseType: null,
        caseStatus: null,
        caseLevel: null,
        caseSource: null,
        caseTime: null,
        caseLocation: null,
        caseDetail: null,
        feedbackDetail: null,
        deptCode: null,
        deptName: null,
        areaCode: null,
        areaName: null,
        reporterName: null,
        reporterIdcard: null,
        reporterPhone: null,
        receiveTime: null,
        receiveOfficerName: null,
        receiveOfficerCode: null,
        receiveDeptCode: null,
        receiveDeptName: null,
        handleTime: null,
        handleOfficerName: null,
        handleOfficerCode: null,
        handleDeptCode: null,
        handleDeptName: null,
        lng: null,
        lat: null,
        flagInvalid: null,
        flagTracked: null,
        etlTime: null,
        ext01: null,
        ext02: null,
        ext03: null,
        ext04: null,
        ext05: null,
        flagDel: null,
        isDrill: 1
      },
      form: {},
      rules: {
        caseCode: [
          { required: true, message: "事件编码不能为空", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList()
    this.getDictList()
  },
  methods: {
    getDictList() {
      listBaseDict({ dictType: 'case_type', pageNum: 1, pageSize: 999 }).then(response => {
        this.caseTypeOptions = response.rows;
      });
      listBaseDict({ dictType: 'case_status', pageNum: 1, pageSize: 999 }).then(response => {
        this.caseStatusOptions = response.rows;
      });
      listBaseDict({ dictType: 'case_level', pageNum: 1, pageSize: 999 }).then(response => {
        this.caseLevelOptions = response.rows;
      });
    },
    getList() {
      this.loading = true
      listToday(this.queryParams).then(response => {
        this.todayList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        id: null,
        caseCode: null,
        caseType: null,
        caseStatus: null,
        caseLevel: null,
        caseSource: null,
        caseTime: null,
        caseLocation: null,
        caseDetail: null,
        feedbackDetail: null,
        deptCode: null,
        deptName: null,
        areaCode: null,
        areaName: null,
        reporterName: null,
        reporterIdcard: null,
        reporterPhone: null,
        receiveTime: null,
        receiveOfficerName: null,
        receiveOfficerCode: null,
        receiveDeptCode: null,
        receiveDeptName: null,
        handleTime: null,
        handleOfficerName: null,
        handleOfficerCode: null,
        handleDeptCode: null,
        handleDeptName: null,
        lng: null,
        lat: null,
        flagInvalid: null,
        flagTracked: null,
        updateTime: null,
        etlTime: null,
        remark: null,
        ext01: null,
        ext02: null,
        ext03: null,
        ext04: null,
        ext05: null,
        flagDel: null,
        isDrill: 1
      }
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加演练事件记录"
    },
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getToday(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改演练事件记录"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateToday(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addToday(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除演练事件记录编号为"' + ids + '"的数据项？').then(function() {
        return delToday(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleStartWorkflow(row) {
      const id = row.id;
      if (this.startWorkflowLoadingId === id) {
        return;
      }
      this.startWorkflowLoadingId = id;

      this.$modal.confirm('是否确认启动应急演练处置流程？').then(() => {
        return getWorkflowByType('drill');
      }).then(response => {
        const workflow = response.data;
        if (!workflow) {
          this.$modal.msgError("未找到演练流程，请联系管理员配置");
          return Promise.reject();
        }
        return startWorkflow(workflow.id, { businessKey: id });
      }).then(response => {
        const instanceId = response.data;
        return listTaskInstance({ instanceId: instanceId, status: 'PENDING' });
      }).then(res => {
        if (res.rows && res.rows.length > 0) {
          const firstTask = res.rows[0];
          return executeTask(firstTask.id, { result: 'pass' }).then(() => {
            return addRecordNode({
              caseId: id,
              handleContent: '演练事件接收与确认',
              operator: ''
            });
          });
        }
        return Promise.reject("启动后未找到待办任务");
      }).then(() => {
        return updateToday({ id: id, caseStatus: '2' });
      }).then(() => {
        this.$modal.msgSuccess("演练流程已启动并完成初步确认");
        this.getList();
      }).catch(err => {
        if (err) {
          console.error(err);
          this.$modal.msgError("操作失败：" + (err.msg || "未知错误"));
        }
      }).finally(() => {
        if (this.startWorkflowLoadingId === id) {
          this.startWorkflowLoadingId = null;
        }
      });
    },
    handleViewProgress(row) {
      listWorkflowInstance({ businessKey: row.id }).then(response => {
        if (response.rows && response.rows.length > 0) {
          const instanceId = response.rows[0].id;
          this.$router.push('/overflow/flowProgress/' + instanceId);
        } else {
          this.$modal.msgError("未找到关联的流程实例");
        }
      });
    },
    handleExport() {
      this.download('case/index/export', {
        ...this.queryParams
      }, `drill_${new Date().getTime()}.xlsx`)
    },
    caseTypeFormatter(row, column) {
      const dictCode = row.caseType;
      const dict = this.caseTypeOptions.find(item => item.dictCode === dictCode);
      return dict ? dict.dictName : dictCode;
    },
    caseStatusFormatter(row, column) {
      const dictCode = row.caseStatus;
      const dict = this.caseStatusOptions.find(item => item.dictCode === dictCode);
      return dict ? dict.dictName : dictCode;
    },
    caseLevelFormatter(row, column) {
      const dictCode = row.caseLevel;
      const dict = this.caseLevelOptions.find(item => item.dictCode === dictCode);
      return dict ? dict.dictName : dictCode;
    }
  }
}
</script>