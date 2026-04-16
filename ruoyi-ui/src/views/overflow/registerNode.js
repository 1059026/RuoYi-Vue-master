import {
  RectNodeModel,
  RectNode,
  CircleNodeModel,
  CircleNode,
  DiamondNodeModel,
  DiamondNode
} from "@logicflow/core";

/** 与流程设计器中「预警响应启动建议」「应急响应」对应的菱形节点类型 */
export const DIAMOND_TASK_NODE_TYPES = ["early_warning_proposal", "emergency_response"];

// ---------------------- Start Node ----------------------
class StartNodeModel extends CircleNodeModel {
  initNodeData(data) {
    super.initNodeData(data);
    this.r = 30;
    this.text.value = "开始";
    this.text.editable = false;
  }
  getNodeStyle() {
    const style = super.getNodeStyle();
    style.fill = "#E1F3D8";
    style.stroke = "#67C23A";
    style.strokeWidth = 2;
    return style;
  }
}
class StartNodeView extends CircleNode {}

// ---------------------- End Node ----------------------
class EndNodeModel extends CircleNodeModel {
  initNodeData(data) {
    super.initNodeData(data);
    this.r = 30;
    this.text.value = "结束";
    this.text.editable = false;
  }
  getNodeStyle() {
    const style = super.getNodeStyle();
    style.fill = "#FDE2E2";
    style.stroke = "#F56C6C";
    style.strokeWidth = 2;
    return style;
  }
}
class EndNodeView extends CircleNode {}

// ---------------------- Task Node ----------------------
class TaskNodeModel extends RectNodeModel {
  initNodeData(data) {
    super.initNodeData(data);
    this.width = 120;
    this.height = 60;
    this.text.editable = false;
  }
  getNodeStyle() {
    const style = super.getNodeStyle();
    // 默认样式
    style.fill = "#FFFFFF";
    style.stroke = "#409EFF";
    style.strokeWidth = 1;
    style.radius = 4;

    // 根据 properties.style 覆盖（如果有）
    // LogicFlow 默认不会自动应用 properties.style，需要手动合并
    if (this.properties.style) {
      Object.assign(style, this.properties.style);
    }
    
    // 兼容旧的 status 属性（setOverFlow 中的逻辑）
    const { status } = this.properties;
    if (status === 'success' || status === 'completed') {
      style.stroke = '#67C23A';
      style.fill = '#F0F9EB';
    } else if (status === 'failed') {
      style.stroke = '#F56C6C';
      style.fill = '#FEF0F0';
    } else if (status === 'running' || status === 'active') {
      style.stroke = '#409EFF';
      style.fill = '#ECF5FF';
      style.strokeDasharray = '3 3';
    }

    return style;
  }
}
class TaskNodeView extends RectNode {}

// ---------------------- Diamond Task Node（业务菱形，样式与 Task 一致） ----------------------
class DiamondTaskNodeModel extends DiamondNodeModel {
  initNodeData(data) {
    super.initNodeData(data);
    // 与矩形任务节点约 120×60 的外接框相近（宽 2·rx，高 2·ry）
    this.rx = 60;
    this.ry = 35;
    this.text.editable = false;
  }
  getNodeStyle() {
    const style = super.getNodeStyle();
    style.fill = "#FFFFFF";
    style.stroke = "#409EFF";
    style.strokeWidth = 1;
    if (style.strokeDasharray) {
      delete style.strokeDasharray;
    }

    if (this.properties.style) {
      Object.assign(style, this.properties.style);
    }

    const { status } = this.properties;
    if (status === "success" || status === "completed") {
      style.stroke = "#67C23A";
      style.fill = "#F0F9EB";
    } else if (status === "failed") {
      style.stroke = "#F56C6C";
      style.fill = "#FEF0F0";
    } else if (status === "running" || status === "active") {
      style.stroke = "#409EFF";
      style.fill = "#ECF5FF";
      style.strokeDasharray = "3 3";
    }

    return style;
  }
}

// ---------------------- Registration Functions ----------------------

export function registerStart(lf) {
  lf.register({
    type: "start",
    view: StartNodeView,
    model: StartNodeModel
  });
}

export function registerEnd(lf) {
  lf.register({
    type: "end",
    view: EndNodeView,
    model: EndNodeModel
  });
}

export function registerTask(lf) {
  lf.register({
    type: "task",
    view: TaskNodeView,
    model: TaskNodeModel
  });
}

/** 预警响应启动建议、应急响应：菱形，复用 DiamondNode 视图 */
export function registerDiamondTaskNodes(lf) {
  DIAMOND_TASK_NODE_TYPES.forEach((type) => {
    lf.register({
      type,
      view: DiamondNode,
      model: DiamondTaskNodeModel
    });
  });
}

export function registerNodes(lf) {
  // 注册所有业务节点类型，这里它们都复用 TaskNode 的实现
  const businessNodeTypes = [
    'event_reception',
    'approval',
    'duty_standby',
    'screen_display',
    'task_disposal',
    'info_publish',
    'report_generation'
  ];

  businessNodeTypes.forEach(type => {
    lf.register({
      type: type,
      view: TaskNodeView,
      model: TaskNodeModel
    });
  });
}
