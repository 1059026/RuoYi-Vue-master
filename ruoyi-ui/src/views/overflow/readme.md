# 应急管理工作流组件 (Overflow Module)

## 1. 简介

本模块是一个基于 LogicFlow 实现的轻量级工作流引擎，专为应急管理业务设计。它支持可视化的流程配置、任务流转、审批控制以及与业务数据（事件）的深度集成。

## 2. 核心架构

### 2.1 数据模型

- **of\_workflow**: 流程定义表。核心字段 `graph_data` 存储 LogicFlow 的 JSON 图数据（节点 nodes 和连线 edges）。
- **of\_workflow\_instance**: 流程实例表。记录流程的运行状态（RUNNING, COMPLETED），通过 `business_key` 关联具体业务（如 `t_case_today` 事件ID）。
- **of\_task\_instance**: 任务实例表。记录流程中每个节点的执行记录。
  - **关键字段**: `assignee` (受让人/审批人ID)，用于快速查询“我的待办”。该字段在创建任务时自动从节点属性 `approver` 中提取。

### 2.2 业务流程

1. **流程配置**: 管理员在 `views/overflow/setOverFlow` 配置流程图，设置节点属性（如审批人、超时时间）。
2. **流程启动**: 在“事件列表” (`views/eventManage/caseList`) 中，针对特定事件启动流程。系统创建 `WorkflowInstance` 并自动执行 Start 节点后的第一个任务。
3. **任务流转**:
   - 后端引擎根据 `graph_data` 解析下一个节点。
   - 若节点属性包含 `approver`，系统自动将其写入 `of_task_instance.assignee`。
4. **审批处理**:
   - 审批人登录后，通过“事件审批” (`views/eventManage/auditList`) 查看待办任务。
   - 调用 `myPendingTasks` 接口，查询 `assignee = 当前用户` 且 `status = 'PENDING'` 的任务。
   - 提交审批结果（pass/reject），引擎根据连线条件 (`condition`) 决定后续流向。

## 3. 前端组件路径

- **流程配置**: `src/views/overflow/setOverFlow/index.vue`
- **流程列表**: `src/views/overflow/getOverFlowList/index.vue`
- **流程进度回显**: `src/views/overflow/flowProgress/index.vue`
- **事件列表 (发起端)**: `src/views/eventManage/caseList/index.vue`
- **事件审批 (处理端)**: `src/views/eventManage/auditList/index.vue`

## 3.2 关键前端 API 位置（快速定位）

- 工作流实例相关：`ruoyi-ui/src/api/overflow/workflowInstance.js`
  - `startWorkflow(workflowId, variables)` → `POST /overflow/workflowInstance/start/{workflowId}`
  - `executeTask(taskId, outputData)` → `POST /overflow/workflowInstance/execute/{taskId}`
- 任务实例相关：`ruoyi-ui/src/api/overflow/taskInstance.js`
  - `listMyPendingTasks(query)` → `GET /overflow/taskInstance/myPendingTasks`

## 3.3 后端代码位置（快速定位）

- Controller：`ruoyi-admin/src/main/java/com/ruoyi/web/controller/overflow/`
  - `OfWorkflowInstanceController`：启动/执行/进度/（按事件ID执行待办）
  - `OfTaskInstanceController`：任务列表/我的待办
- Service：`ruoyi-system/src/main/java/com/ruoyi/system/service/impl/overflow/`
  - `OfWorkflowInstanceServiceImpl`：引擎核心（start/execute/findNextNode/createTaskInstance）
- Mapper：`ruoyi-system/src/main/resources/mapper/overflow/`
  - `OfWorkflowInstanceMapper.xml`：实例查询（含 business\_key、status 过滤）
  - `OfTaskInstanceMapper.xml`：任务查询；`myPendingTasks` 里 join 事件表

## 3.1 调度中心大屏点位触发（新增）

当大屏点位被点击时，仅需传入事件ID（`eventId`），后端会：

1. 以 `eventId` 写入 `of_workflow_instance.business_key` 创建或复用 `RUNNING` 实例
2. 若首个待办节点为 `screen_display`，则自动以 `result=pass` 完成该节点
3. 创建下一节点待办（通常为 `task_disposal`）并返回其任务ID

接口：`POST /overflow/workflowInstance/screen/start`

请求体示例：

```json
{
  "eventId": 123,
  "workflowType": "system"
}
```

返回体示例（data）：

```json
{
  "instanceId": 1001,
  "instanceStatus": "RUNNING",
  "pendingTaskId": 2002,
  "pendingTaskNodeType": "task_disposal",
  "created": true
}
```

### 3.1.1 当前实现状态（与文档对齐说明）

- 文档中定义的 `POST /overflow/workflowInstance/screen/start`：目前**后端未实现**（readme 里的目标接口）。
- 为了支持“大屏只传 eventId 触发流转”，已补充一个可用接口：
  - `POST /overflow/workflowInstance/executeByEventId/{eventId}`
  - 行为：用 `eventId`（即 `business_key`）定位 RUNNING 实例 → 找到该实例下第一个 `PENDING` 任务 → 执行该任务 → 返回执行结果与下一待办。

### 3.1.2 为什么不能把 eventId 直接当 taskId

- `taskId` 是 `of_task_instance.id`（任务实例主键），来源于“待办任务列表”的 `task_id` 字段。
- `eventId`/`businessKey` 是 `t_case_today.id`，会写入 `of_workflow_instance.business_key`。
- 两者是不同表的主键，语义不同、数值可能偶然相等但不可依赖。

对应 SQL（我的待办）：

- `task_id`：`t.id AS task_id`（t=of\_task\_instance）
- `case_id`：`c.id AS case_id`（c=t\_case\_today）
- `business_key`：`wi.business_key`，并通过 `wi.business_key = c.id` 关联事件

### 3.1.3 大屏触发的推荐调用链（不依赖前端大屏代码）

**A. 已有实例 RUNNING，想直接“自动通过当前节点进入下一节点”**

1. 调用：`POST /overflow/workflowInstance/executeByEventId/{eventId}`
2. 请求体：`{"result":"pass"}`
3. 分支说明：后端根据 `outputData.result` 与连线 `edge.properties.condition` 精确匹配决定走向（例如 `pass/reject`）。

**B. 还未启动实例，需要先启动再流转**

1. 先拿工作流定义：`GET /overflow/workflow/type/{workflowType}`（返回 workflowId）
2. 启动实例：`POST /overflow/workflowInstance/start/{workflowId}`，body 传 `{"businessKey": eventId}`
3. 如需自动通过“首节点 screen\_display”并创建下一待办：
   - 目前推荐用 `executeByEventId` 做一步自动通过（或按实例/任务查询后再执行）。

### 3.1.4 executeByEventId 的返回值约定

接口：`POST /overflow/workflowInstance/executeByEventId/{eventId}`

返回 data 示例：

```json
{
  "instanceId": 1001,
  "executedTaskId": 2001,
  "nextPendingTaskId": 2002,
  "nextPendingTaskNodeType": "task_disposal"
}
```

### 3.1.5 常见故障排查（NoSuchMethodError）

如果出现类似：

`NoSuchMethodError: IOfWorkflowInstanceService.xxx(...)`

通常是运行时加载的 `ruoyi-system` 依赖 jar 仍是旧版本（接口已改，但服务未更新）。

- 建议在项目根目录执行 `mvn -DskipTests clean package` 后重启后端进程。
- 避免只替换 `ruoyi-admin` 包但未同步更新 `ruoyi-system` 依赖的情况。

### 3.1.6 当前已做的最小后端约束（防跳跃式通过）

- 执行任务时强制校验：任务必须处于 `PENDING`（待处理）状态，否则直接拒绝。
- 说明：这是最小化约束，先把“用错误 taskId / 重放请求 / 非待办状态执行”这类跳跃式通过堵住。

### 3.1.7 审批节点约束（当前已实现）

- 当任务 `node_type == approval` 且 `assignee` 有值时：仅允许 `assignee == 当前登录用户` 执行该任务。
- 通用的“按事件ID自动执行当前待办”接口不会自动通过审批节点：若当前待办为审批节点，会直接拒绝并提示去“事件审批”页面处理。

## 4. 权限控制规则 (Permission Control)

本项目遵循 RuoYi-Vue 的标准权限控制规范，即 **后端 Controller 的权限注解与数据库** **`sys_menu`** **表中的** **`perms`** **字段保持一致**。

### 4.1 权限字符串映射表

| 功能模块      | 前端菜单路径                           | 权限标识 (perms)                    | 对应后端 Controller                                                       | 说明                     |
| :-------- | :------------------------------- | :------------------------------ | :-------------------------------------------------------------------- | :--------------------- |
| **事件列表**  | `eventManage/caseList/index`     | `eventManage:caseList:list`     | `OfWorkflowInstanceController.startWorkflow`                          | 拥有查看事件列表权限的用户通常也有权启动流程 |
| **事件审批**  | `eventManage/auditList/index`    | `eventManage:auditList:list`    | `OfTaskInstanceController.*OfWorkflowInstanceController.executeTask`  | 核心审批权限。拥有此权限可查询待办、执行任务 |
| **工作流查看** | `overflow/flowProgress/index`    | `overflow:flowProgress:list`    | `OfWorkflowInstanceController.*` (除 start/execute 外)                  | 用于查看流程图、导出实例列表等        |
| **流程配置**  | `overflow/setOverFlow/index`     | `overflow:setOverFlow:list`     | `OfWorkflowController.add/editBaseDeptController.*PersonController.*` | 流程设计器的相关数据接口           |
| **流程列表**  | `overflow/getOverFlowList/index` | `overflow:getOverFlowList:list` | `OfWorkflowController.list/remove`                                    | 流程定义的查询与删除             |

### 4.2 开发注意

- **新增接口时**: 请务必使用上述表格中已存在的、符合业务场景的权限字符串，避免随意创造如 `overflow:taskInstance:list` 这样数据库中不存在的标识，否则会导致 403 错误。
- **角色授权**: 确保角色在“系统管理 -> 角色管理”中勾选了上述对应的菜单和按钮权限。

## 5. 数据格式示例 (graph\_data)

```json
{
  "nodes": [
    {
      "id": "node_1",
      "type": "task",
      "properties": {
        "nodeType": "approval",
        "approver": "101",  // 用户ID，将映射到 of_task_instance.assignee
        "timeoutEnabled": true
      }
    }
  ],
  "edges": [
    {
      "sourceNodeId": "node_1",
      "targetNodeId": "node_2",
      "properties": {
        "condition": "pass" // 流转条件
      }
    }
  ]
}
```

## 6. 待优化项（等待指令再实施）

以下是为了“防越权/防并发/保证流程串行一致性”的后端约束建议，先记录在此，后续按你的指令逐项落地。

### 6.1 任务执行安全

- 执行任务时校验 `assignee`：如果任务配置了处理人，仅允许该用户执行（管理员/特权另议）。
- 执行任务时校验实例状态：任务所属 `of_workflow_instance.status` 必须为 `RUNNING`。
- 统一返回业务错误码：区分“已完成/非待办/越权/实例结束”等场景，便于前端提示。

### 6.2 并发与幂等

- 加锁防双击/并发重复推进：同一 `taskId` 的执行应具备行级锁或乐观锁。
- 串行流程保证单待办：同一 `instanceId` 同时最多存在一个 `PENDING`（否则按事件查询时可能出现多个待办导致误操作）。

### 6.3 实例幂等（按事件ID）

- 同一 `business_key(eventId)` 同一 `workflowId` 同时只允许一个 `RUNNING`（避免大屏反复点击创建多条实例）。
- 对应实现位置：`ruoyi-system` 的实例查询/创建逻辑 + 数据库约束/事务策略（二选一或组合）。

### 6.4 大屏专用接口对齐 readme

- 补齐 `POST /overflow/workflowInstance/screen/start`：
  - 入参：`eventId`、`workflowType`
  - 行为：创建或复用 RUNNING 实例；若首个待办为 `screen_display` 则自动 `result=pass` 完成；返回下一待办（通常 `task_disposal`）。 

6.5 目前已开发的任务节点node_type名称对应以下数据中的type

```vue
nodeOptions: [
        { type: 'event_reception', name: '事件接收与确认', icon: 'el-icon-warning-outline' },
        { type: 'approval', name: '人工研判/审批', icon: 'el-icon-s-check' },
        { type: 'duty_standby', name: '保持值班状态', icon: 'el-icon-time' },
        { type: 'screen_display', name: '调度中心大屏推送', icon: 'el-icon-monitor' },
        { type: 'task_disposal', name: '任务处置', icon: 'el-icon-truck' },
        { type: 'info_publish', name: '信息发布', icon: 'el-icon-chat-dot-round' },
        { type: 'report_generation', name: '生成报告', icon: 'el-icon-document' }
      ],
```

