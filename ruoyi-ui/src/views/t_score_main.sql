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

 Date: 15/04/2026 15:38:18
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for t_score_main
-- ----------------------------
DROP TABLE IF EXISTS `t_score_main`;
CREATE TABLE `t_score_main`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '评分ID',
  `event_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '事件ID（关联你的事件表）',
  `config_code` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '预案编码 001/002/003/004',
  `total_score` decimal(5, 2) NULL DEFAULT 0.00 COMMENT '最终总分',
  `score_user` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '评分人（值班长账号/姓名）',
  `score_remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '评分备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评分时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_event_id`(`event_id` ASC) USING BTREE COMMENT '一个事件只评一次'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '应急事件评分主表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_score_main
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
