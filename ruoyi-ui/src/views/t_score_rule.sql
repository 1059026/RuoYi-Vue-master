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

 Date: 15/04/2026 10:34:18
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for t_score_rule
-- ----------------------------
DROP TABLE IF EXISTS `t_score_rule`;
CREATE TABLE `t_score_rule`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `config_code` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '预案编码：000=公共基础，001=山体滑坡，002=交通事故，003=消防事故，004=安全生产',
  `rule_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评分细则名称',
  `rule_desc` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '评分细则说明',
  `default_score` tinyint NOT NULL DEFAULT 5 COMMENT '默认分值 0-5分',
  `sort_num` int NOT NULL DEFAULT 1 COMMENT '排序号（越小越靠前）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 22 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '应急事件处理评分细则表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_score_rule
-- ----------------------------
INSERT INTO `t_score_rule` VALUES (1, '000', '响应及时性', '接报后是否在规定时间内启动应急响应', 5, 1, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (2, '000', '指挥调度规范性', '应急指挥、人员调度是否规范有序', 5, 2, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (3, '000', '信息上报准确性', '事件信息上报是否及时、准确、完整', 5, 3, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (4, '000', '现场处置合规性', '现场处置流程是否符合应急规范', 5, 4, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (5, '000', '善后处理完整性', '事件善后、复盘、整改是否落实到位', 5, 5, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (6, '001', '滑坡监测预警处置', '是否及时响应监测预警并疏散群众', 5, 1, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (7, '001', '危险区域人员撤离', '危险区域群众是否全部安全撤离无遗漏', 5, 2, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (8, '001', '滑坡现场围挡管控', '是否对滑坡区域进行有效围挡、禁止进入', 5, 3, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (9, '001', '次生灾害防范', '是否防范二次滑坡、泥石流等次生灾害', 5, 4, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (10, '002', '现场交通管制', '是否快速实施交通管制、避免拥堵扩大', 5, 1, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (11, '002', '伤员救援及时性', '是否第一时间开展伤员救助与转运', 5, 2, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (12, '002', '事故现场保护', '是否规范保护事故现场、固定证据', 5, 3, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (13, '002', '道路快速恢复', '是否快速清理现场、恢复道路通行', 5, 4, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (14, '003', '火情快速处置', '是否第一时间使用消防器材控制火情', 5, 1, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (15, '003', '人员疏散救援', '是否有序疏散被困人员、无伤亡遗漏', 5, 2, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (16, '003', '易燃易爆管控', '是否对易燃易爆区域/物品进行安全管控', 5, 3, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (17, '003', '明火彻底扑灭', '是否确保明火完全扑灭、无复燃风险', 5, 4, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (18, '004', '设备停机切断', '是否第一时间关停危险设备、切断能源', 5, 1, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (19, '004', '作业人员撤离', '是否快速组织作业人员撤离至安全区域', 5, 2, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (20, '004', '隐患现场隔离', '是否对事故隐患区域进行隔离警示', 5, 3, '2026-04-15 10:29:21', '2026-04-15 10:29:21');
INSERT INTO `t_score_rule` VALUES (21, '004', '安全整改落实', '是否立即开展隐患排查与整改措施', 5, 4, '2026-04-15 10:29:21', '2026-04-15 10:29:21');

SET FOREIGN_KEY_CHECKS = 1;
