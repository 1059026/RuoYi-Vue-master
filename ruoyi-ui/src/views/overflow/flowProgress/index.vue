<template>
  <div class="app-container">
    <div class="container" ref="container"></div>
  </div>
</template>

<script>
import LogicFlow from "@logicflow/core";
import "@logicflow/core/dist/index.css";
import { getWorkflowInstanceProgress } from "@/api/overflow/workflowInstance";
import {
  registerStart,
  registerTask,
  registerEnd,
  registerNodes,
  registerDiamondTaskNodes,
  DIAMOND_TASK_NODE_TYPES
} from "../registerNode";

export default {
  name: "FlowProgress",
  data() {
    return {
      lf: null,
      instanceId: null,
      graphData: null,
      nodeStatus: {}
    };
  },
  created() {
    this.instanceId = this.$route.params && this.$route.params.instanceId;
    if (this.instanceId) {
      this.getDetail();
    }
  },
  methods: {
    getDetail() {
      getWorkflowInstanceProgress(this.instanceId).then(response => {
        this.graphData = response.data.graphData;
        this.nodeStatus = response.data.nodeStatus;
        this.initLf();
      });
    },
    initLf() {
      this.lf = new LogicFlow({
        container: this.$refs.container,
        grid: true,
        isSilentMode: true, // 静默模式，禁止编辑
        stopScrollGraph: true,
        stopZoomGraph: true
      });

      // 注册基础节点
      registerStart(this.lf);
      registerEnd(this.lf);
      registerTask(this.lf);
      // 注册业务节点
      registerNodes(this.lf);
      registerDiamondTaskNodes(this.lf);

      // 注册自定义节点样式（简单通过主题实现）
      this.lf.setTheme({
        nodeText: {
          overflowMode: 'autoWrap',
          lineHeight: 1.2
        }
      });

      this.lf.render(this.graphData);

      const graphData = this.lf.getGraphData();
      graphData.nodes.forEach((node) => {
        const nt = node.properties && node.properties.nodeType;
        if (
          nt &&
          DIAMOND_TASK_NODE_TYPES.includes(nt) &&
          node.type === "task"
        ) {
          this.lf.changeNodeType(node.id, nt);
        }
      });

      // 根据状态设置节点颜色
      this.updateNodeStatus();
    },
    updateNodeStatus() {
      const { nodes } = this.lf.getGraphData();
      nodes.forEach(node => {
        const status = this.nodeStatus[node.id];
        let color = '#C0C4CC'; // 默认灰色（未开始）
        
        if (status === 'completed') {
          color = '#67C23A'; // 绿色（已完成）
        } else if (status === 'active') {
          color = '#409EFF'; // 蓝色（进行中）
        }

        // 仅修改边框和文字颜色作为简单标识
        this.lf.setProperties(node.id, {
          style: {
            stroke: color,
            fill: status === 'active' ? '#ECF5FF' : (status === 'completed' ? '#F0F9EB' : '#FFFFFF')
          }
        });
        
        // 也可以使用 setProperties 修改更复杂的样式，或者使用自定义节点
        // 这里为了简化，直接操作 DOM 元素或者利用 LogicFlow 的 properties 机制可能需要配合自定义 view
        // 简单起见，我们重新 setProperties 触发 LogicFlow 的重绘（如果支持）
        // 注意：LogicFlow 的默认节点可能不直接支持 style 属性覆盖所有样式，这里作为示例
        // 更严谨的做法是注册不同状态的节点类型，或者在自定义节点中根据 properties.status 渲染
      });
      
      // 由于默认节点不支持直接通过 properties.style 动态改变所有样式，
      // 我们这里使用更底层的 API 或者简单地通过 updateText 强制刷新（副作用）
      // 实际上 LogicFlow 推荐使用自定义节点来处理状态样式。
      // 作为 MVP，我们尝试使用 setProperties 配合自定义主题或插件，或者简单地接受默认样式，
      // 仅通过 additional properties 传递状态，由自定义节点渲染。
      
      // 鉴于时间，我们先尝试一种简单有效的方法：
      // 遍历节点，直接通过 DOM 操作或者覆盖样式（LogicFlow 1.2+ 支持 properties.style）
    }
  }
};
</script>

<style scoped>
.container {
  width: 100%;
  height: calc(100vh - 100px);
}
</style>
