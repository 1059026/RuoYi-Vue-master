<template>
  <div class="logic-flow-view">
    <div class="demo-control">
      <el-button @click="goBack" icon="el-icon-back" circle style="margin-right: 10px;"></el-button>
      <el-button @click="handleOpenSaveDialog" type="primary">保存流程</el-button>
      <el-button @click="api_startWorkflowSimulation" type="success">模拟执行</el-button>
      <el-button @click="api_resetWorkflowStatus" type="warning">重置状态</el-button>
    </div>
    <div id="LF-view" ref="container"></div>

    <!-- Node Selection Drawer -->
    <el-drawer
      title="选择后续节点"
      :visible.sync="drawerVisible"
      :append-to-body="true"
      direction="rtl"
      size="300px"
    >
      <div class="node-options-list">
        <div
          v-for="item in nodeOptions"
          :key="item.type"
          class="node-option-item"
          @click="addNode(item)"
        >
          <i :class="item.icon" />
          <span>{{ item.name }}</span>
        </div>
      </div>
    </el-drawer>

    <!-- Node Configuration Dialog -->
    <el-dialog
      :title="isReadOnlyView ? '查看节点信息' : (editNodeId ? '编辑节点' : '新增节点')"
      :visible.sync="dialogVisible"
      width="500px"
      @close="onDialogClose"
    >
      <el-form v-if="currentNodeType" :model="formModels[currentNodeType]" label-width="100px">
        <!-- 事件接收与确认节点表单 -->
        <template v-if="currentNodeType === 'event_reception'">
          <div style="padding: 20px; text-align: center; color: #909399;">
            暂无配置，单击确定直接置入流程
          </div>
        </template>

        <!-- 人工研判/审批节点表单 -->
        <template v-if="currentNodeType === 'approval'">
          <el-form-item label="审批部门">
            <el-select 
              v-model="formModels.approval.department" 
              placeholder="请选择审批部门" 
              :disabled="isReadOnlyView" 
              clearable 
              filterable
              @change="handleDeptChange"
            >
              <el-option
                v-for="item in deptOptions"
                :key="item.deptId"
                :label="item.deptName"
                :value="item.deptId"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="审批人">
            <el-select 
              v-model="formModels.approval.approver" 
              placeholder="请选择审批人" 
              :disabled="isReadOnlyView" 
              filterable 
              clearable
            >
              <el-option
                v-for="item in personOptions"
                :key="item.userId"
                :label="item.nickName"
                :value="item.userId"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="超时上报">
            <el-checkbox v-model="formModels.approval.timeoutEnabled" :disabled="isReadOnlyView">启用</el-checkbox>
          </el-form-item>
          <el-form-item label="超时时间" v-if="formModels.approval.timeoutEnabled">
            <el-input-number v-model="formModels.approval.timeoutHours" :min="0" :disabled="isReadOnlyView" controls-position="right" style="width: 80px;"></el-input-number> 小时
            <el-input-number v-model="formModels.approval.timeoutMinutes" :min="0" :max="59" :disabled="isReadOnlyView" controls-position="right" style="width: 80px;"></el-input-number> 分
            <el-input-number v-model="formModels.approval.timeoutSeconds" :min="0" :max="59" :disabled="isReadOnlyView" controls-position="right" style="width: 80px;"></el-input-number> 秒
          </el-form-item>
          <el-alert type="info" :show-icon="true">
            当前节点历史任务处置速度为：{{ getTimeoutSuggestionText('approval') }}
          </el-alert>
        </template>

        <!-- 保持值班状态节点表单 -->
        <template v-if="currentNodeType === 'duty_standby'">
          <div style="padding: 20px; text-align: center; color: #909399;">
            暂无配置，单击确定直接置入流程
          </div>
        </template>

        <!-- 调度中心大屏节点表单 -->
        <template v-if="currentNodeType === 'screen_display'">
          <div style="padding: 20px; text-align: center; color: #909399;">
            暂无配置，单击确定直接置入流程
          </div>
        </template>

        <!-- 任务处置节点表单 -->
        <template v-if="currentNodeType === 'task_disposal'">
          <el-form-item label="超时上报">
            <el-checkbox v-model="formModels.task_disposal.timeoutEnabled" :disabled="isReadOnlyView">启用</el-checkbox>
          </el-form-item>
          <el-form-item label="超时时间" v-if="formModels.task_disposal.timeoutEnabled">
            <el-input-number v-model="formModels.task_disposal.timeoutHours" :min="0" :disabled="isReadOnlyView" controls-position="right" style="width: 80px;"></el-input-number> 小时
            <el-input-number v-model="formModels.task_disposal.timeoutMinutes" :min="0" :max="59" :disabled="isReadOnlyView" controls-position="right" style="width: 80px;"></el-input-number> 分
            <el-input-number v-model="formModels.task_disposal.timeoutSeconds" :min="0" :max="59" :disabled="isReadOnlyView" controls-position="right" style="width: 80px;"></el-input-number> 秒
          </el-form-item>
          <el-alert type="info" :show-icon="true">
            当前节点历史任务处置速度为：{{ getTimeoutSuggestionText('task_disposal') }}
          </el-alert>
        </template>

        <!-- 信息推送节点表单 -->
        <template v-if="currentNodeType === 'info_publish'">
          <el-form-item label="通知部门">
            <el-select v-model="formModels.info_publish.targetDepts" multiple placeholder="请选择通知部门" :disabled="isReadOnlyView">
              <el-option
                v-for="item in deptOptions"
                :key="item.deptId"
                :label="item.deptName"
                :value="item.deptId"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="超时上报">
            <el-checkbox v-model="formModels.info_publish.timeoutEnabled" :disabled="isReadOnlyView">启用</el-checkbox>
          </el-form-item>
          <el-form-item label="超时时间" v-if="formModels.info_publish.timeoutEnabled">
            <el-input-number v-model="formModels.info_publish.timeoutHours" :min="0" :disabled="isReadOnlyView" controls-position="right" style="width: 80px;"></el-input-number> 小时
            <el-input-number v-model="formModels.info_publish.timeoutMinutes" :min="0" :max="59" :disabled="isReadOnlyView" controls-position="right" style="width: 80px;"></el-input-number> 分
            <el-input-number v-model="formModels.info_publish.timeoutSeconds" :min="0" :max="59" :disabled="isReadOnlyView" controls-position="right" style="width: 80px;"></el-input-number> 秒
          </el-form-item>
          <el-alert type="info" :show-icon="true">
            当前节点历史任务处置速度为：{{ getTimeoutSuggestionText('info_publish') }}
          </el-alert>
        </template>

        <!-- 生成报告节点表单 -->
        <template v-if="currentNodeType === 'report_generation'">
          <div style="padding: 20px; text-align: center; color: #909399;">
            无需配置，触发时自动生成报告
          </div>
        </template>

      </el-form>
      <span v-if="!isReadOnlyView" slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitForm">确 定</el-button>
      </span>
    </el-dialog>

    <!-- Save Workflow Dialog -->
    <el-dialog
      title="保存流程"
      :visible.sync="saveDialogVisible"
      width="500px"
    >
      <el-form :model="workflowForm" label-width="100px">
        <el-form-item label="流程名称">
          <el-input v-model="workflowForm.name"></el-input>
        </el-form-item>
        <el-form-item label="流程描述">
          <el-input type="textarea" v-model="workflowForm.description"></el-input>
        </el-form-item>
        <el-form-item label="备注">
          <el-input type="textarea" v-model="workflowForm.remark"></el-input>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="saveDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="handleSave">确 定</el-button>
      </span>
    </el-dialog>

    <!-- 连线配置抽屉 -->
    <el-drawer
      title="配置连线条件"
      :visible.sync="edgeDrawerVisible"
      direction="rtl"
      size="300px"
    >
      <div style="padding: 20px;">
        <el-form :model="edgeForm" label-width="80px">
          <el-form-item label="流转条件">
            <el-select v-model="edgeForm.condition" placeholder="请选择条件">
              <el-option label="通过" value="pass"></el-option>
              <el-option label="不通过" value="reject"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="submitEdgeForm">保存配置</el-button>
          </el-form-item>
        </el-form>
      </div>
    </el-drawer>
  </div>
</template>

<script>
import LogicFlow from "@logicflow/core";
import "@logicflow/core/dist/index.css";
import { getWorkflow, addWorkflow, updateWorkflow } from "@/api/overflow/workflow";
import { getAverageDurationByNodeType } from "@/api/overflow/taskInstance";
import { listDept } from "@/api/system/dept";
import { listUser } from "@/api/system/user";
import { Menu } from "@logicflow/extension";
import "@logicflow/extension/lib/style/index.css";
import { registerStart, registerTask, registerNodes } from "../registerNode";

const demoData = {
  nodes: [
    {
      id: "start-node",
      type: "start",
      x: 200,
      y: 150
    }
  ],
  edges: []
};

export default {
  name: "SetOverFlow",
  data() {
    return {
      lf: null,
      graphData: null,
      drawerVisible: false,
      nodeOptions: [
        { type: 'event_reception', name: '事件接收与确认', icon: 'el-icon-warning-outline' },
        { type: 'approval', name: '人工研判/审批', icon: 'el-icon-s-check' },
        { type: 'duty_standby', name: '保持值班状态', icon: 'el-icon-time' },
        { type: 'screen_display', name: '调度中心大屏推送', icon: 'el-icon-monitor' },
        { type: 'task_disposal', name: '任务处置', icon: 'el-icon-truck' },
        { type: 'info_publish', name: '信息发布', icon: 'el-icon-chat-dot-round' },
        { type: 'report_generation', name: '生成报告', icon: 'el-icon-document' }
      ],
      lastNodeId: 'start-node', // 记录最后一个节点ID，用于连接
      sourceNodeId: null, // 记录作为分支起点的节点ID
      dialogVisible: false, // 控制配置弹窗的显示
      currentNodeType: null, // 当前正在配置的节点类型
      editNodeId: null, // 记录正在编辑的节点ID
      isReadOnlyView: false, // 标记是否为只读查看模式
      saveDialogVisible: false, // 控制保存弹窗的显示
      edgeDrawerVisible: false, // 控制连线配置抽屉的显示
      currentEdgeId: null, // 当前编辑的连线ID
      edgeForm: { // 连线表单数据
        condition: ''
      },
      deptOptions: [], // 部门列表数据
      personOptions: [], // 人员列表数据
      workflowForm: { // 流程表单
        id: null,
        name: '',
        description: '',
        remark: ''
      },
      averageDurationMillisByNodeType: {},
      formModels: { // 存放所有节点类型的表单数据
        event_reception: {},
        approval: {
          approver: '',
          department: '',
          timeoutEnabled: false,
          timeoutHours: 0,
          timeoutMinutes: 0,
          timeoutSeconds: 0,
          timeoutMillis: 0
        },
        duty_standby: {},
        screen_display: {},
        task_disposal: {
          timeoutEnabled: false,
          timeoutHours: 0,
          timeoutMinutes: 0,
          timeoutSeconds: 0,
          timeoutMillis: 0
        },
        info_publish: {
          targetDepts: [],
          timeoutEnabled: false,
          timeoutHours: 0,
          timeoutMinutes: 0,
          timeoutSeconds: 0,
          timeoutMillis: 0
        },
        report_generation: {}
      },
    };
  },
  mounted() {
    this.initLf();
    this.loadWorkflow();
    this.getDeptList();
    this.getPersonList();
  },
  methods: {
    // 获取部门列表
    getDeptList() {
      listDept().then(response => {
        this.deptOptions = response.data;
      });
    },
    // 获取人员列表
    getPersonList(deptId) {
      const query = { pageNum: 1, pageSize: 999 };
      if (deptId) {
        query.deptId = deptId;
      }
      listUser(query).then(response => {
        this.personOptions = response.rows;
      });
    },
    // 部门选择变化时触发
    handleDeptChange(val) {
      this.formModels.approval.approver = null;
      this.getPersonList(val);
    },
    async fetchAverageDuration(nodeType) {
      const timeoutNodeTypes = ['approval', 'task_disposal', 'info_publish'];
      if (!timeoutNodeTypes.includes(nodeType)) {
        return;
      }
      if (this.averageDurationMillisByNodeType[nodeType] !== undefined) {
        return;
      }
      try {
        const res = await getAverageDurationByNodeType(nodeType);
        const averageDurationMillis = res?.data?.averageDurationMillis ?? 0;
        this.$set(this.averageDurationMillisByNodeType, nodeType, Number(averageDurationMillis) || 0);
      } catch (error) {
        this.$set(this.averageDurationMillisByNodeType, nodeType, 0);
      }
    },
    formatDurationText(durationMillis) {
      const totalSeconds = Math.max(0, Math.floor((durationMillis || 0) / 1000));
      const hours = Math.floor(totalSeconds / 3600);
      const minutes = Math.floor((totalSeconds % 3600) / 60);
      const seconds = totalSeconds % 60;
      if (hours > 0) {
        return `${hours}小时${minutes}分${seconds}秒`;
      }
      return `${minutes}分${seconds}秒`;
    },
    getTimeoutSuggestionText(nodeType) {
      const durationMillis = this.averageDurationMillisByNodeType[nodeType];
      if (durationMillis === undefined) {
        return '--分--秒';
      }
      return this.formatDurationText(durationMillis);
    },
    initLf() {
      LogicFlow.use(Menu);
      this.lf = new LogicFlow({
        container: this.$refs.container,
        grid: true,
        keyboard: {
          enabled: true
        },
        snapline: true
      });
      
      // 注册节点
      registerStart(this.lf);
      registerTask(this.lf);
      registerNodes(this.lf);

      // 设置右键菜单
      this.lf.extension.menu.setMenuConfig({
        nodeMenu: [
          {
            text: '编辑',
            callback: (node) => {
              if (node.type === 'task') {
                this.handleEditNode(node);
              } else {
                this.$message.warning('初始节点不支持编辑');
              }
            }
          },
          {
            text: '删除',
            callback: (node) => {
              if (node.type === 'start') {
                 this.$message.warning('初始节点不允许删除');
                 return;
              }
              this.lf.deleteNode(node.id);
            }
          }
        ]
      });

      this.render();
      // 节点点击事件：打开抽屉，准备添加后继节点
      this.lf.on("node:click", ({ data }) => {
        this.sourceNodeId = data.id;
        this.drawerVisible = true;
      });

      // 连线点击事件
      this.lf.on("edge:click", ({ data }) => {
        this.openEdgeDrawer(data);
      });

      // 画布点击事件：关闭所有抽屉和弹窗
      this.lf.on("blank:click", () => {
        this.drawerVisible = false;
        this.edgeDrawerVisible = false;
        this.sourceNodeId = null;
      });
    },

    // 打开连线配置抽屉
    openEdgeDrawer(edgeData) {
      this.currentEdgeId = edgeData.id;
      this.edgeDrawerVisible = true;
      this.drawerVisible = false;
      
      // 回显连线数据
      this.edgeForm = {
        condition: edgeData.properties?.condition || ''
      };
    },
    // 提交连线表单
    submitEdgeForm() {
      this.lf.setProperties(this.currentEdgeId, {
        condition: this.edgeForm.condition
      });
      // 更新连线文本显示
      this.lf.updateText(this.currentEdgeId, this.edgeForm.condition === 'pass' ? '通过' : (this.edgeForm.condition === 'reject' ? '不通过' : this.edgeForm.condition));
      this.edgeDrawerVisible = false;
      this.$message.success('连线配置已保存');
    },
    loadWorkflow() {
      const id = this.$route.query && this.$route.query.id;
      if (id) {
        getWorkflow(id).then(response => {
          this.workflowForm = {
            id: response.data.id,
            name: response.data.name,
            description: response.data.description,
            remark: response.data.remark
          };
          if (response.data.graphData) {
            this.lf.render(JSON.parse(response.data.graphData));
            // 初始化 lastNodeId，以便可以继续添加
            const graphData = this.lf.getGraphData();
            if (graphData.nodes.length > 0) {
              this.lastNodeId = graphData.nodes[graphData.nodes.length - 1].id;
            }
          }
        });
      }
    },
    handleOpenSaveDialog() {
      this.saveDialogVisible = true;
    },
    handleSave() {
      const graphData = this.lf.getGraphData();
      const dataToSave = {
        ...this.workflowForm,
        graphData: JSON.stringify(graphData)
      };

      if (dataToSave.id != null) {
        updateWorkflow(dataToSave).then(response => {
          this.$message.success("更新成功");
          this.saveDialogVisible = false;
          this.goBack();
        });
      } else {
        addWorkflow(dataToSave).then(response => {
          this.$message.success("保存成功");
          this.saveDialogVisible = false;
          this.goBack();
        });
      }
    },
    goBack() {
      this.$router.push("/overflow/getOverFlowList");
    },
    render() {
      this.lf.render(demoData);
    },
    getGraphData() {
      this.graphData = this.lf.getGraphData();
      console.log(this.graphData);
      this.$message.success("数据已打印到控制台");
    },
    // 从抽屉中选择一个节点并添加到画布
    addNode(item) {
      this.isReadOnlyView = false; // 确保不是只读模式
      this.editNodeId = null; // 确保进入新增模式
      this.currentNodeType = item.type; // 设置当前要配置的节点类型
      this.fetchAverageDuration(item.type);
      
      // 重置对应类型的表单，避免显示旧数据
      if (this.formModels[item.type]) {
        Object.keys(this.formModels[item.type]).forEach(key => {
          this.formModels[item.type][key] = '';
        });
      }

      this.dialogVisible = true; // 打开配置弹窗
      this.drawerVisible = false; // 关闭抽屉
    },
    // 右键编辑节点时调用
    handleEditNode(node) {
      const { id, properties } = node;
      this.isReadOnlyView = false; // 确保不是只读模式
      this.editNodeId = id;
      this.currentNodeType = properties.nodeType;
      this.fetchAverageDuration(properties.nodeType);

      // 将节点的属性回填到表单模型中
      this.formModels[this.currentNodeType] = { ...properties };

      this.dialogVisible = true;
    },
    // 查看已执行节点的详情
    showNodeDetails(node) {
      const { properties } = node;
      this.isReadOnlyView = true; // 设置为只读模式
      this.currentNodeType = properties.nodeType;
      this.fetchAverageDuration(properties.nodeType);

      // 将节点的属性回填到表单模型中
      this.formModels[this.currentNodeType] = { ...properties };

      this.dialogVisible = true;
    },
    // 弹窗关闭时的回调，重置状态
    onDialogClose() {
      this.isReadOnlyView = false;
      this.editNodeId = null;
      this.sourceNodeId = null; // 重置起点ID
    },
    // 提交表单，在画布中创建或更新节点
    submitForm() {
      const formContent = this.formModels[this.currentNodeType];
      const nodeName = this.nodeOptions.find(opt => opt.type === this.currentNodeType).name;

      const timeoutNodeTypes = ['approval', 'task_disposal', 'info_publish'];
      if (timeoutNodeTypes.includes(this.currentNodeType) && formContent.timeoutEnabled) {
        const { timeoutHours, timeoutMinutes, timeoutSeconds } = formContent;
        formContent.timeoutMillis = (timeoutHours * 3600 + timeoutMinutes * 60 + timeoutSeconds) * 1000;
      }

      if (this.editNodeId) {
        // --- 编辑模式 ---
        this.lf.setProperties(this.editNodeId, {
          ...formContent
        });
        this.lf.updateText(this.editNodeId, nodeName);
        this.$message.success("节点修改成功");
      } else {
        // --- 新增模式 ---
        const newNodeId = `node_${new Date().getTime()}`;
        
        // 确定源节点，如果用户没有点击，则默认为最后一个节点
        const fromNodeId = this.sourceNodeId || this.lastNodeId;
        const sourceNodeModel = this.lf.getNodeModelById(fromNodeId);

        // 判断是否是真正的“分支”（即从非末端节点引出）
        const isBranching = this.sourceNodeId && this.sourceNodeId !== this.lastNodeId;

        // 如果是创建分支，新节点的位置应该在源节点的下方；否则在同一水平线
        const newY = isBranching ? sourceNodeModel.y + 120 : sourceNodeModel.y;
        
        this.lf.addNode({
          id: newNodeId,
          type: 'task',
          x: sourceNodeModel.x + 200,
          y: newY,
          text: nodeName,
          properties: {
            nodeType: this.currentNodeType,
            ...formContent
          }
        });

        this.lf.addEdge({
          sourceNodeId: fromNodeId,
          targetNodeId: newNodeId,
        });

        // 只有在主干上追加或从末端节点引出新节点时，才更新 lastNodeId
        if (!isBranching) {
          this.lastNodeId = newNodeId;
        }
        
        this.$message.success("节点添加成功");
      }

      this.dialogVisible = false;
      this.editNodeId = null; // 重置编辑状态
      this.sourceNodeId = null; // 重置分支起点ID
    },
    // API: 模拟执行工作流
    async api_startWorkflowSimulation() {
      this.api_resetWorkflowStatus();
      await this.sleep(200);

      const { nodes, edges } = this.lf.getGraphData();
      
      const adjacencyList = new Map();
      edges.forEach(edge => {
        if (!adjacencyList.has(edge.sourceNodeId)) {
          adjacencyList.set(edge.sourceNodeId, []);
        }
        adjacencyList.get(edge.sourceNodeId).push(edge.targetNodeId);
      });

      const startNode = nodes.find(node => node.type === 'start');
      if (!startNode) {
        this.$message.error("未找到起始节点");
        return;
      }
      
      this.$message.info("流程模拟开始...");

      const queue = [startNode.id];
      const visited = new Set();

      while (queue.length > 0) {
        const currentNodeId = queue.shift();

        if (visited.has(currentNodeId)) continue;
        visited.add(currentNodeId);

        this.lf.setProperties(currentNodeId, { status: 'running' });
        await this.sleep(1500);

        this.lf.setProperties(currentNodeId, { status: 'success' });
        
        const nextNodes = adjacencyList.get(currentNodeId);
        if (nextNodes && nextNodes.length > 0) {
          for (const nextNodeId of nextNodes) {
            if (!visited.has(nextNodeId)) {
              queue.push(nextNodeId);
            }
          }
        }
        await this.sleep(500);
      }

      this.$message.success("流程模拟执行完毕！");
    },
    // API: 重置所有节点状态
    api_resetWorkflowStatus() {
      const graphData = this.lf.getGraphData();
      graphData.nodes.forEach(node => {
        // 使用 setProperties 并传入 undefined 来移除属性
        this.lf.setProperties(node.id, { status: undefined });
      });
      this.$message.info("流程状态已重置");
    },
    // 帮助函数，用于创建延迟
    sleep(ms) {
      return new Promise(resolve => setTimeout(resolve, ms));
    }
  }
};
</script>

<style>
.logic-flow-view {
  height: 100vh;
  position: relative;
}
#LF-view {
  width: 100%;
  height: 90%;
}
.demo-control {
  position: absolute;
  top: 10px;
  right: 20px;
  z-index: 2;
}
.node-options-list {
  padding: 0 10px;
}
.node-option-item {
  padding: 10px 15px;
  cursor: pointer;
  display: flex;
  align-items: center;
  border-bottom: 1px solid #f0f0f0;
  transition: background-color 0.2s;
}
.node-option-item:hover {
  background-color: #f5f7fa;
}
.node-option-item i {
  margin-right: 10px;
  font-size: 20px;
  color: #555;
}
</style>
