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

 Date: 13/04/2026 16:37:01
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for t_base_dict
-- ----------------------------
DROP TABLE IF EXISTS `t_base_dict`;
CREATE TABLE `t_base_dict`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `dict_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '字典类型',
  `type_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '字典类型的名称',
  `dict_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '字典项的编码',
  `dict_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '字典项的名称',
  `sort` int NULL DEFAULT NULL COMMENT '排序值',
  `parent_id` int NULL DEFAULT NULL COMMENT '父级ID',
  `parent_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '父级编码',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `ext01` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `ext02` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `ext03` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `ext04` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL,
  `ext05` json NULL,
  `flag_disabled` int NULL DEFAULT NULL COMMENT '禁用标记',
  `flag_del` int NULL DEFAULT NULL COMMENT '删除标记',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_base_dict_type_code`(`dict_type` ASC, `dict_code` ASC) USING BTREE,
  INDEX `idx_base_dict_sort`(`dict_type` ASC, `sort` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 25618 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '字典表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_base_dict
-- ----------------------------
INSERT INTO `t_base_dict` VALUES (22251, 'case_status', '事件状态', '1', '未启动', 10, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (22252, 'case_status', '事件状态', '2', '已启动', 20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (22253, 'case_status', '事件状态', '3', '已结束', 30, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (22263, 'case_status_simple', '事件状态-简', '20', '接报', 20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (22264, 'case_status_simple', '事件状态-简', '80', '处置', 80, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (22265, 'case_status_simple', '事件状态-简', '100', '反馈', 100, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (22266, 'case_level', '事件级别', '1', '轻微', 10, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (22267, 'case_level', '事件级别', '2', '一般', 20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (22268, 'case_level', '事件级别', '3', '重大', 30, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25406, 'icon_map_cctv_type', '监控图标', 'NULL', '/ss-biz-gongan/icons/cctv-0.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25407, 'icon_map_cctv_type', '监控图标', '0', '/ss-biz-gongan/icons/cctv-0.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25408, 'icon_map_cctv_type', '监控图标', '1', '/ss-biz-gongan/icons/cctv-1.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25409, 'icon_map_cctv_type_status', '监控图标（带状态）', 'NULL-1', '/ss-biz-gongan/icons/cctv-0-1.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25410, 'icon_map_cctv_type_status', '监控图标（带状态）', '0-1', '/ss-biz-gongan/icons/cctv-0-1.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25411, 'icon_map_cctv_type_status', '监控图标（带状态）', '1-1', '/ss-biz-gongan/icons/cctv-1-1.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25412, 'icon_map_cctv_type_status', '监控图标（带状态）', 'NULL-0', '/ss-biz-gongan/icons/cctv-0-0.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25413, 'icon_map_cctv_type_status', '监控图标（带状态）', '0-0', '/ss-biz-gongan/icons/cctv-0-0.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25414, 'icon_map_cctv_type_status', '监控图标（带状态）', '1-0', '/ss-biz-gongan/icons/cctv-1-0.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25427, 'icon_map_event', '事件图标', 'NULL', '/ss-biz-gongan/icons/event.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25428, 'icon_map_event', '事件图标', '1', '/ss-biz-gongan/icons/event-1.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25429, 'icon_map_event', '事件图标', '2', '/ss-biz-gongan/icons/event-2.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25430, 'icon_map_event', '事件图标', '3', '/ss-biz-gongan/icons/event-3.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25431, 'icon_map_event', '事件图标', '4', '/ss-biz-gongan/icons/event-4.png', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25559, 'cctv_status', '监控状态', '0', '离线', 10, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25560, 'cctv_status', '监控状态', '1', '在线', 20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25561, 'cctv_type', '监控类型', '0', '枪机', 10, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25562, 'cctv_type', '监控类型', '1', '球机', 20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25567, 'device_status', '设备状态', '0', '离线', 10, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25568, 'device_status', '设备状态', '1', '在线', 20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25569, 'device_type', '设备类型', '1', '通讯装备', 10, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25570, 'device_type', '设备类型', '2', '医疗设备', 20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25571, 'device_type', '设备类型', '3', '救援设备', 30, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25572, 'device_type', '设备类型', '4', '供电装备', 30, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25573, 'device_type', '设备类型', '5', '警用摩托', 30, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25578, 'event_level', '事件级别', '1', '一级', 10, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25579, 'event_level', '事件级别', '2', '二级', 20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25580, 'event_level', '事件级别', '3', '三级', 30, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25581, 'event_level', '事件级别', '4', '四级', 40, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25582, 'event_status', '事件状态', '1', '已预警', 10, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25583, 'event_status', '事件状态', '2', '已归档', 20, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25600, 'person_group_code', '人员组别', '1', '总指挥部', NULL, NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25601, 'person_group_code', '人员组别', '2', '医疗救援组', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25602, 'person_group_code', '人员组别', '3', '现场保障组', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25603, 'person_group_code', '人员组别', '4', '后勤支持组', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25604, 'person_group_code', '人员组别', '5', '机动预备组', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25605, 'duty_status', '值班状态', '1', '出勤', 1, 0, NULL, '正常到岗值班', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25606, 'duty_status', '值班状态', '2', '请假', 2, 0, NULL, '申请获批后未值班', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25607, 'duty_status', '值班状态', '3', '迟到', 3, 0, NULL, '未按时到岗值班', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25608, 'duty_status', '值班状态', '4', '早退', 4, 0, NULL, '未到值班结束时间离岗', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25609, 'duty_status', '值班状态', '5', '旷工', 5, 0, NULL, '无申请未到岗值班', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25610, 'duty_status', '值班状态', '6', '加班', 6, 0, NULL, '正常值班外额外值守', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25611, 'case_type', '警情细类', '001', '山体滑坡', 1, NULL, NULL, '山体滑坡类警情', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25612, 'case_type', '警情细类', '002', '交通事故', 2, NULL, NULL, '交通事故类警情', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25613, 'case_type', '警情细类', '003', '安全生产', 3, NULL, NULL, '安全生产类警情', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25614, 'case_type', '警情细类', '004', '消防事故', 4, NULL, NULL, '消防事故类警情', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25615, 'things_type', '物资类型', '1', '应急救援类', 10, NULL, NULL, '应急救援相关物资分类', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25616, 'things_type', '物资类型', '2', '医疗防护类', 20, NULL, NULL, '医疗防护相关物资分类', NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_base_dict` VALUES (25617, 'things_type', '物资类型', '3', '生活保障类', 30, NULL, NULL, '生活保障相关物资分类', NULL, NULL, NULL, NULL, NULL, NULL, NULL);

SET FOREIGN_KEY_CHECKS = 1;
