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

 Date: 02/04/2026 10:53:42
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for t_case_today
-- ----------------------------
DROP TABLE IF EXISTS `t_case_today`;
CREATE TABLE `t_case_today`  (
  `id` int NOT NULL COMMENT '事件ID',
  `case_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '事件编码',
  `case_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '事件细类',
  `case_status` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '事件状态',
  `case_level` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '事件级别',
  `show_bigscreen` int NULL DEFAULT NULL COMMENT '是否大屏显示:0不显示1显示',
  `finish_publish` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否完成发布0未完成1已完成',
  `case_source` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '事件来源',
  `case_time` datetime NULL DEFAULT NULL COMMENT '案发时间',
  `case_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '案发地点',
  `case_detail` varchar(4000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '案件详情',
  `feedback_detail` varchar(4000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '反馈内容',
  `dept_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '归属部门编码',
  `dept_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '归属部门名称',
  `area_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '归属区划编码',
  `area_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '归属区划名称',
  `reporter_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '报警人姓名',
  `reporter_idcard` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '报警人身份证号',
  `reporter_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '报警人电话',
  `receive_time` datetime NULL DEFAULT NULL COMMENT '接警时间',
  `receive_officer_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接警人姓名',
  `receive_officer_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接警人工号',
  `receive_dept_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接警部门编码',
  `receive_dept_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接警部门名称',
  `handle_time` datetime NULL DEFAULT NULL COMMENT '处警时间',
  `handle_officer_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接警人姓名',
  `handle_officer_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接警人工号',
  `handle_dept_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '处警部门编码',
  `handle_dept_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '处警部门名称',
  `lng` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '经度（X）',
  `lat` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '纬度（Y）',
  `flag_invalid` int NULL DEFAULT NULL COMMENT '是否无效',
  `flag_tracked` int NULL DEFAULT NULL COMMENT '是否关注',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `etl_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'ETL时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `ext01` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `ext02` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `ext03` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `ext04` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL,
  `ext05` json NULL,
  `flag_del` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_case_today_code`(`case_code` ASC) USING BTREE,
  INDEX `idx_case_today_time`(`case_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '今日事件记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of t_case_today
-- ----------------------------
INSERT INTO `t_case_today` VALUES (1765036839, 'JD2025-12-07T00:00:39.099+08:00', '003', '2', '1', NULL, NULL, '进贤县应急管理局', '2025-12-07 00:00:39', '火炬广场', '上报人反映火炬广场区域突发爆炸事故，现场有不明声响，疑似有人员受困，急需紧急救援力量到场处置', NULL, '360111', '青山湖区应急六大队', '', '青山湖区', '匿名', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.965000', '28.695000', NULL, NULL, '2026-03-30 15:14:47', '2025-12-07 00:00:39', '', '其他', '应急资源请求', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765037139, 'JD2025-12-07T00:05:39.126+08:00', '002', '2', '1', 1, NULL, '进贤县应急管理局', '2025-12-07 00:05:39', '南昌航空大学前湖校区', '上报人称南昌航空大学前湖校区内出现洪涝积水，部分楼栋底层被淹，有学生被困，请求立即派救援人员', NULL, '360102', '东湖区应急三大队', '', '东湖区', '刘剑平', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.825000', '28.650000', NULL, NULL, '2026-03-30 15:19:08', '2025-12-07 00:05:39', '', '业务咨询', '法律援助', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765037439, 'JD2025-12-07T00:10:39.126+08:00', '001', '3', '3', 0, '1', '东湖区消防大队', '2025-12-07 00:10:39', '红谷滩万达广场', '上报人反映红谷滩万达广场周边突发山体滑坡，土石滑落至广场边缘，现场有群众滞留，急需组织人员疏散', NULL, '360124', '进贤县应急十大队', '', '进贤县', '李晓燕', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.845500', '28.695500', NULL, NULL, '2026-03-30 15:22:03', '2025-12-07 00:10:39', '', '聚集上访', '企业受灾情况反映', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765037739, 'JD2025-12-07T00:15:39.118+08:00', '004', '1', '2', NULL, NULL, '南昌县消防中队', '2025-12-07 00:15:39', '高新图书馆', '上报人称高新图书馆内部突发火灾，火势蔓延较快已波及两层区域，现场有浓烟，请求消防力量到场全力扑救', NULL, '360104', '青云谱区应急五大队', '', '青云谱区', '卓孝坚', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.990000', '28.690000', NULL, NULL, '2026-03-25 10:39:49', '2025-12-07 00:15:39', '', '风险预警', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765038039, 'JD2025-12-07T00:20:39.091+08:00', '004', '1', '1', NULL, NULL, '安义县医院急诊科', '2025-12-07 00:20:39', '艾溪湖森林公园西门', '上报人反映艾溪湖森林公园西门处突发森林火灾，火势向林区内部蔓延，周边有植被，急需专业扑救队伍', NULL, '360121', '南昌县应急九大队', '', '南昌县', '林曌', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.985500', '28.695500', NULL, NULL, '2026-03-19 11:06:39', '2025-12-07 00:20:39', '', '其他', '其他事件', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765038339, 'JD2025-12-07T00:25:39.119+08:00', '001', '1', '1', NULL, NULL, '西湖区消防救援站', '2025-12-07 00:25:39', '八一公园南门', '上报人称八一公园南门附近发生山体滑坡，土石堵塞园路，园内有游客未及时撤离，请求快速组织人员疏散', NULL, '360112', '新建区应急七大队', '', '新建区', '刘巧莉', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.897000', '28.683000', NULL, NULL, '2026-03-19 11:06:35', '2025-12-07 00:25:39', '', '其他', '应急资源归还', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765038639, 'JD2025-12-07T00:30:39.121+08:00', '002', '1', '1', NULL, NULL, '安义县医院急诊科', '2025-12-07 00:30:39', '九龙湖公园北门', '上报人反映九龙湖公园北门区域因短时强降雨引发洪涝，积水没过路面，有市民被困在公园内，请求救援', NULL, '360124', '进贤县应急十大队', '', '进贤县', '齐卫林', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.795500', '28.615500', NULL, NULL, '2026-03-19 11:06:37', '2025-12-07 00:30:39', '', '聚集上访', '受灾群众聚集', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765038939, 'JD2025-12-07T00:35:39.118+08:00', '003', '1', '2', NULL, NULL, '新建区森林消防队', '2025-12-07 00:35:39', '瑶湖郊野公园', '上报人称瑶湖郊野公园内突发爆炸事故，现场产生冲击波，疑似有设施损毁，有人员受伤，急需紧急救援', NULL, '360121', '南昌县应急九大队', '', '南昌县', '林经炅', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '116.055500', '28.705500', NULL, NULL, '2026-03-19 11:06:41', '2025-12-07 00:35:39', '', '安全生产', '危害公共安全', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765039239, 'JD2025-12-07T00:40:39.133+08:00', '002', '1', '2', NULL, NULL, '青云谱区应急指挥中心', '2025-12-07 00:40:39', '南昌昌北国际机场T2航站楼', '上报人反映昌北机场T2航站楼内一部电梯突发故障停运，轿厢内有多名乘客被困，无人员受伤，请求救援', NULL, '360123', '安义县应急二大队', '', '安义县', '谢施为', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.915500', '28.865500', NULL, NULL, NULL, '2025-12-07 00:40:39', '', '监测预警', '举报化工厂违规排放', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765039539, 'JD2025-12-07T00:45:39.110+08:00', '002', '1', '3', NULL, NULL, '东湖区消防大队', '2025-12-07 00:45:39', '江西师范大学瑶湖校区', '上报人称江西师大瑶湖校区内多处出现洪涝积水，学生宿舍底层进水，有多名学生受困，请求紧急救援', NULL, '360113', '红谷滩区应急八大队', '', '红谷滩区', '匿名', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '116.025500', '28.695500', NULL, NULL, NULL, '2025-12-07 00:45:39', '', '其他', '应急资源请求', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765039839, 'JD2025-12-07T00:50:39.105+08:00', '002', '1', '2', NULL, NULL, '南昌市第一医院急诊科', '2025-12-07 00:50:39', '豫章小学', '上报人反映豫章小学内教学楼一部电梯故障，轿厢内有3名学生被困，孩子出现哭闹情况，请求快速救援', NULL, '360123', '安义县应急二大队', '', '安义县', '匿名', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.890000', '28.692000', NULL, NULL, NULL, '2025-12-07 00:50:39', '', '其他', '其他事件', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765040139, 'JD2025-12-07T00:55:39.122+08:00', '002', '1', '1', NULL, NULL, '南昌市第一医院急诊科', '2025-12-07 00:55:39', '江西艺术中心', '上报人称江西艺术中心周边因降雨引发洪涝，场馆入口被积水封堵，有工作人员被困内部，请求立即救援', NULL, '360112', '新建区应急七大队', '', '新建区', '张华静', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.955000', '28.690000', NULL, NULL, NULL, '2025-12-07 00:55:39', '', '紧急救援', '动物疫情', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765040439, 'JD2025-12-07T01:00:39.133+08:00', '004', '1', '2', NULL, NULL, '安义县医院急诊科', '2025-12-07 01:00:39', '西湖万达广场', '上报人反映西湖万达广场周边突发森林火灾，火势借助风力扩散，周边有商铺，急需专业队伍到场扑救', NULL, '360124', '进贤县应急十大队', '', '进贤县', '郑春霞', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.885000', '28.640000', NULL, NULL, NULL, '2025-12-07 01:00:39', '', '自然灾害', '坠物伤人', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765040739, 'JD2025-12-07T01:05:39.088+08:00', '004', '1', '1', NULL, NULL, '东湖区消防大队', '2025-12-07 01:05:39', '南昌国际博览中心', '上报人称南昌国际博览中心展厅内突发火灾，火势较大伴随浓烟，现场有参展物资，请求消防全力扑救', NULL, '360111', '青山湖区应急六大队', '', '青山湖区', '匿名', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.790000', '28.620000', NULL, NULL, NULL, '2025-12-07 01:05:39', '', '公共卫生', '避难场所纠纷', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765041039, 'JD2025-12-07T01:10:39.114+08:00', '004', '1', '1', NULL, NULL, '青云谱区应急指挥中心', '2025-12-07 01:10:39', '象湖公园北门', '上报人反映象湖公园北门外侧林区突发森林火灾，火势向公园内部蔓延，有游客在附近，急需扑救疏散', NULL, '360103', '西湖区应急四大队', '', '西湖区', '凌利书', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.895500', '28.625500', NULL, NULL, NULL, '2025-12-07 01:10:39', '', '紧急救援', '动物疫情', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765041339, 'JD2025-12-07T01:15:39.117+08:00', '003', '1', '3', NULL, NULL, '青云谱区应急指挥中心', '2026-03-23 16:59:45', '青山湖公园正门', '上报人称青山湖公园正门附近有化学品泄漏，现场有刺鼻气味，疑似危化品，请求专业处置队伍到场处理', NULL, '360111', '青山湖区应急六大队', '', '青山湖区', '林运义', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.935500', '28.685500', NULL, NULL, '2026-03-24 14:13:20', '2025-12-07 01:15:39', '', '公共卫生', '安置纠纷', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765041639, 'JD2025-12-07T01:20:39.085+08:00', '002', '1', '2', NULL, NULL, '青山湖区120急救中心', '2026-03-23 16:58:45', '天香园', '上报人反映天香园景区内因持续降雨引发洪涝，多处景观区域积水，有游客被困在园区内，请求紧急救援', NULL, '360104', '青云谱区应急五大队', '', '青云谱区', '王晨明', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.945000', '28.665000', NULL, NULL, '2026-03-24 14:13:00', '2025-12-07 01:20:39', '', '公共卫生', '物资分配纠纷', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765041939, 'JD2025-12-07T01:25:39.100+08:00', '001', '1', '2', NULL, NULL, '南昌市第一医院急诊科', '2026-03-23 16:57:45', '包家花园', '上报人称包家花园小区内突发洪涝，多个单元楼底层进水，有老人和小孩被困家中，请求快速派救援人员', NULL, '360124', '进贤县应急十大队', '', '进贤县', '陈炎生', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.910000', '28.640000', NULL, NULL, '2026-03-24 14:10:40', '2025-12-07 01:25:39', '', '紧急救援', '洪涝灾害', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765042239, 'JD2025-12-07T01:30:39.124+08:00', '001', '1', '2', NULL, NULL, '进贤县应急管理局', '2026-03-23 16:58:35', '阳明公园', '上报人反映阳明公园内观光电梯突发故障，轿厢悬停在半空，内有2名老人被困，身体无大碍，请求救援', NULL, '360112', '新建区应急七大队', '', '新建区', '林世玉', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.888000', '28.695000', NULL, NULL, '2026-03-24 14:13:00', '2025-12-07 01:30:39', '', '自然灾害', '阻碍应急管理人员执行公务', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765042539, 'JD2025-12-07T01:35:39.110+08:00', '003', '1', '2', NULL, NULL, '青山湖区120急救中心', '2026-03-23 16:48:00', '绳金塔景区', '上报人称绳金塔景区内突发爆炸事故，疑似燃气泄漏引发，现场有轻微损毁，有1名游客轻微受伤，请求救援', NULL, '360111', '青山湖区应急六大队', '', '青山湖区', '马越', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.905500', '28.655500', NULL, NULL, '2026-03-24 14:13:00', '2025-12-07 01:35:39', '', '其他', '应急资源归还', NULL, NULL, NULL, NULL);
INSERT INTO `t_case_today` VALUES (1765042839, 'JD2025-12-07T01:40:39.124+08:00', '003', '1', '2', NULL, NULL, '南昌县消防中队', '2026-03-23 16:48:00', '梅湖景区', '上报人反映梅湖景区内一处设施突发爆炸事故，现场有碎片飞溅，有工作人员受困，情况紧急，请求紧急救援', NULL, '360123', '安义县应急二大队', '', '安义县', '张玉珠', '', '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '115.915000', '28.595000', NULL, NULL, '2026-03-24 14:13:00', '2025-12-07 01:40:39', '', '安全生产', '工厂违规存放危化品', NULL, NULL, NULL, NULL);

SET FOREIGN_KEY_CHECKS = 1;
