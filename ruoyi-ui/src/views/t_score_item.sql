/*
 Navicat Premium Dump SQL

 Source Server         : 公司服务器
 Source Server Type    : MySQL
 Source Server Version : 80405 (8.4.5)
 Source Host           : 192.168.0.102:3333
 Source Schema         : nc_yingji

 Target Server Type    : MySQL
 Target Server Version : 80405 (8.4.5)
 File Encoding         : 65001

 Date: 15/04/2026 15:38:24
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for t_score_item
-- ----------------------------
DROP TABLE IF EXISTS `t_score_item`;
CREATE TABLE `t_score_item`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `score_id` bigint NOT NULL COMMENT '关联主表 score_id',
  `event_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '事件ID',
  `rule_id` bigint NOT NULL COMMENT '评分细则ID（来自emergency_score_rule）',
  `score` tinyint NOT NULL COMMENT '该项得分 0-5',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '打分时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_score_id`(`score_id` ASC) USING BTREE,
  INDEX `idx_event_id`(`event_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '应急事件评分明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_score_item
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
