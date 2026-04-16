```sql
-- ----------------------------
-- 1. 工作流定义表
-- 存储流程图的设计模板
-- ----------------------------
DROP TABLE IF EXISTS `of_workflow`;
CREATE TABLE `of_workflow` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) NOT NULL COMMENT '流程名称',
  `description` varchar(1024) DEFAULT NULL COMMENT '流程描述',
  `graph_data` longtext COMMENT '流程图的JSON数据',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='工作流定义表';

-- ----------------------------
-- 2. 工作流实例表
-- 记录每一次工作流的运行实例
-- ----------------------------
DROP TABLE IF EXISTS `of_workflow_instance`;
CREATE TABLE `of_workflow_instance` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '实例ID',
  `workflow_id` bigint(20) NOT NULL COMMENT '关联的工作流定义ID',
  `status` varchar(32) NOT NULL DEFAULT 'RUNNING' COMMENT '实例状态 (RUNNING, COMPLETED, FAILED, PAUSED)',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_workflow_id` (`workflow_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='工作流实例表';

-- ----------------------------
-- 3. 任务实例表
-- 记录工作流中每个节点在某次运行中的状态
-- ----------------------------
DROP TABLE IF EXISTS `of_task_instance`;
CREATE TABLE `of_task_instance` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `instance_id` bigint(20) NOT NULL COMMENT '关联的工作流实例ID',
  `node_id_ref` varchar(255) NOT NULL COMMENT '对应流程图中的节点ID',
  `node_type` varchar(255) DEFAULT NULL COMMENT '节点业务类型 (approval, instruction, etc.)',
  `status` varchar(32) NOT NULL DEFAULT 'PENDING' COMMENT '任务状态 (PENDING, RUNNING, SUCCESS, FAILED, SKIPPED)',
  `input_data` json DEFAULT NULL COMMENT '任务执行的输入数据',
  `output_data` json DEFAULT NULL COMMENT '任务执行的输出数据',
  `start_time` datetime DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '结束时间',
  PRIMARY KEY (`id`),
  KEY `idx_instance_id` (`instance_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='任务实例表';
```