/*
 Navicat Premium Dump SQL

 Source Server         : 公司服务器
 Source Server Type    : MySQL
 Source Server Version : 80405 (8.4.5)
 Source Host           : 192.168.0.35:3333
 Source Schema         : nc_yingji

 Target Server Type    : MySQL
 Target Server Version : 80405 (8.4.5)
 File Encoding         : 65001

 Date: 11/03/2026 10:16:26
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for of_workflow
-- ----------------------------
DROP TABLE IF EXISTS `of_workflow`;
CREATE TABLE `of_workflow`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '流程名称',
  `description` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '流程描述',
  `graph_data` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '流程图的JSON数据',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '工作流定义表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of of_workflow
-- ----------------------------
INSERT INTO `of_workflow` VALUES (1, '第一个测试任务流', '牛逼牛逼牛逼', '{\"nodes\":[{\"id\":\"start-node\",\"type\":\"start\",\"x\":200,\"y\":150,\"properties\":{\"width\":80,\"height\":80},\"text\":{\"x\":200,\"y\":150,\"value\":\"+\"}},{\"id\":\"node_1773133199122\",\"type\":\"task\",\"x\":400,\"y\":150,\"properties\":{\"nodeType\":\"approval\",\"approver\":\"\",\"department\":\"\",\"width\":120,\"height\":60},\"text\":{\"x\":400,\"y\":150,\"value\":\"审批\"}},{\"id\":\"node_1773133201850\",\"type\":\"task\",\"x\":600,\"y\":150,\"properties\":{\"nodeType\":\"instruction\",\"target\":\"\",\"content\":\"\",\"width\":120,\"height\":60},\"text\":{\"x\":600,\"y\":150,\"value\":\"指令下达\"}},{\"id\":\"node_1773133204194\",\"type\":\"task\",\"x\":800,\"y\":150,\"properties\":{\"nodeType\":\"notification\",\"width\":120,\"height\":60},\"text\":{\"x\":800,\"y\":150,\"value\":\"任务通知\"}},{\"id\":\"node_1773133206275\",\"type\":\"task\",\"x\":780,\"y\":25,\"properties\":{\"nodeType\":\"timer\",\"width\":120,\"height\":60},\"text\":{\"x\":780,\"y\":25,\"value\":\"定时任务\"}},{\"id\":\"node_1773133209514\",\"type\":\"task\",\"x\":980,\"y\":25,\"properties\":{\"nodeType\":\"feedback\",\"width\":120,\"height\":60},\"text\":{\"x\":980,\"y\":25,\"value\":\"状态反馈\"}}],\"edges\":[{\"id\":\"2c474631-d695-446b-8dab-3375da042393\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"start-node\",\"targetNodeId\":\"node_1773133199122\",\"sourceAnchorId\":\"start-node_1\",\"targetAnchorId\":\"node_1773133199122_3\",\"startPoint\":{\"x\":240,\"y\":150},\"endPoint\":{\"x\":340,\"y\":150},\"pointsList\":[{\"x\":240,\"y\":150},{\"x\":340,\"y\":150}]},{\"id\":\"14fb69e7-0ea9-4d1a-83ae-91f2639c7b1f\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"node_1773133199122\",\"targetNodeId\":\"node_1773133201850\",\"sourceAnchorId\":\"node_1773133199122_1\",\"targetAnchorId\":\"node_1773133201850_3\",\"startPoint\":{\"x\":460,\"y\":150},\"endPoint\":{\"x\":540,\"y\":150},\"pointsList\":[{\"x\":460,\"y\":150},{\"x\":540,\"y\":150}]},{\"id\":\"d12d7972-79cb-4846-8087-2e69a6b5629f\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"node_1773133201850\",\"targetNodeId\":\"node_1773133204194\",\"sourceAnchorId\":\"node_1773133201850_1\",\"targetAnchorId\":\"node_1773133204194_3\",\"startPoint\":{\"x\":660,\"y\":150},\"endPoint\":{\"x\":740,\"y\":150},\"pointsList\":[{\"x\":660,\"y\":150},{\"x\":740,\"y\":150}]},{\"id\":\"84927278-f693-4f7b-996d-41e67525f875\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"node_1773133201850\",\"targetNodeId\":\"node_1773133206275\",\"sourceAnchorId\":\"node_1773133201850_1\",\"targetAnchorId\":\"node_1773133206275_3\",\"startPoint\":{\"x\":660,\"y\":150},\"endPoint\":{\"x\":720,\"y\":25},\"pointsList\":[{\"x\":660,\"y\":150},{\"x\":705,\"y\":150},{\"x\":705,\"y\":25},{\"x\":720,\"y\":25}]},{\"id\":\"6d449adb-b06c-45bc-a5da-90bdfb32d967\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"node_1773133206275\",\"targetNodeId\":\"node_1773133209514\",\"sourceAnchorId\":\"node_1773133206275_1\",\"targetAnchorId\":\"node_1773133209514_3\",\"startPoint\":{\"x\":840,\"y\":25},\"endPoint\":{\"x\":920,\"y\":25},\"pointsList\":[{\"x\":840,\"y\":25},{\"x\":920,\"y\":25}]}]}', '', '2026-03-10 17:00:32', '', NULL, '');
INSERT INTO `of_workflow` VALUES (2, '第二个测试流程', '还是牛逼', '{\"nodes\":[{\"id\":\"start-node\",\"type\":\"start\",\"x\":200,\"y\":150,\"properties\":{\"width\":80,\"height\":80},\"text\":{\"x\":200,\"y\":150,\"value\":\"+\"}},{\"id\":\"node_1773133270602\",\"type\":\"task\",\"x\":400,\"y\":150,\"properties\":{\"nodeType\":\"approval\",\"approver\":\"11\",\"department\":\"22\",\"width\":120,\"height\":60},\"text\":{\"x\":400,\"y\":150,\"value\":\"审批\"}},{\"id\":\"node_1773133274339\",\"type\":\"task\",\"x\":600,\"y\":150,\"properties\":{\"nodeType\":\"instruction\",\"target\":\"33\",\"content\":\"44\",\"width\":120,\"height\":60},\"text\":{\"x\":600,\"y\":150,\"value\":\"指令下达\"}},{\"id\":\"node_1773133279418\",\"type\":\"task\",\"x\":800,\"y\":150,\"properties\":{\"nodeType\":\"notification\",\"width\":120,\"height\":60},\"text\":{\"x\":800,\"y\":150,\"value\":\"任务通知\"}},{\"id\":\"node_1773133282898\",\"type\":\"task\",\"x\":262,\"y\":792,\"properties\":{\"nodeType\":\"feedback\",\"width\":120,\"height\":60},\"text\":{\"x\":262,\"y\":792,\"value\":\"状态反馈\"}},{\"id\":\"node_1773133287218\",\"type\":\"task\",\"x\":845,\"y\":792,\"properties\":{\"nodeType\":\"timer\",\"width\":120,\"height\":60},\"text\":{\"x\":845,\"y\":792,\"value\":\"定时任务\"}}],\"edges\":[{\"id\":\"898302b9-9dfa-4d95-8e4a-d91d0fe43429\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"start-node\",\"targetNodeId\":\"node_1773133270602\",\"sourceAnchorId\":\"start-node_1\",\"targetAnchorId\":\"node_1773133270602_3\",\"startPoint\":{\"x\":240,\"y\":150},\"endPoint\":{\"x\":340,\"y\":150},\"pointsList\":[{\"x\":240,\"y\":150},{\"x\":340,\"y\":150}]},{\"id\":\"6081a610-72e7-486f-b597-f7e6a9e88493\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"node_1773133270602\",\"targetNodeId\":\"node_1773133274339\",\"sourceAnchorId\":\"node_1773133270602_1\",\"targetAnchorId\":\"node_1773133274339_3\",\"startPoint\":{\"x\":460,\"y\":150},\"endPoint\":{\"x\":540,\"y\":150},\"pointsList\":[{\"x\":460,\"y\":150},{\"x\":540,\"y\":150}]},{\"id\":\"2aca60c2-6df9-40f1-8cad-f246300539d9\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"node_1773133274339\",\"targetNodeId\":\"node_1773133279418\",\"sourceAnchorId\":\"node_1773133274339_1\",\"targetAnchorId\":\"node_1773133279418_3\",\"startPoint\":{\"x\":660,\"y\":150},\"endPoint\":{\"x\":740,\"y\":150},\"pointsList\":[{\"x\":660,\"y\":150},{\"x\":740,\"y\":150}]},{\"id\":\"e38aae18-772f-48cb-a1ba-845b2b7b186c\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"node_1773133274339\",\"targetNodeId\":\"node_1773133282898\",\"sourceAnchorId\":\"node_1773133274339_1\",\"targetAnchorId\":\"node_1773133282898_3\",\"startPoint\":{\"x\":660,\"y\":150},\"endPoint\":{\"x\":202,\"y\":792},\"pointsList\":[{\"x\":660,\"y\":150},{\"x\":675,\"y\":150},{\"x\":675,\"y\":471},{\"x\":187,\"y\":471},{\"x\":187,\"y\":792},{\"x\":202,\"y\":792}]},{\"id\":\"07293ea2-2dd8-4fdc-8458-0d0c0b7d5dca\",\"type\":\"polyline\",\"properties\":{},\"sourceNodeId\":\"node_1773133282898\",\"targetNodeId\":\"node_1773133287218\",\"sourceAnchorId\":\"node_1773133282898_1\",\"targetAnchorId\":\"node_1773133287218_3\",\"startPoint\":{\"x\":322,\"y\":792},\"endPoint\":{\"x\":785,\"y\":792},\"pointsList\":[{\"x\":322,\"y\":792},{\"x\":785,\"y\":792}]}]}', '', '2026-03-10 17:02:14', '', '2026-03-11 10:06:56', '');

SET FOREIGN_KEY_CHECKS = 1;
