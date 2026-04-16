package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 今日警情记录对象 t_case_today
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
public class TCaseToday extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 警情ID */
    private Long id;

    /** 警情编码 */
    @Excel(name = "警情编码")
    private String caseCode;

    /** 警情细类 */
    @Excel(name = "警情细类")
    private String caseType;

    /** 警情状态 */
    @Excel(name = "警情状态")
    private String caseStatus;

    /** 警情级别 */
    @Excel(name = "警情级别")
    private String caseLevel;

    /** 警情来源 */
    @Excel(name = "警情来源")
    private String caseSource;

    /** 案发时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "案发时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date caseTime;

    /** 案发地点 */
    @Excel(name = "案发地点")
    private String caseLocation;

    /** 案件详情 */
    @Excel(name = "案件详情")
    private String caseDetail;

    /** 反馈内容 */
    @Excel(name = "反馈内容")
    private String feedbackDetail;

    /** 归属部门编码 */
    @Excel(name = "归属部门编码")
    private String deptCode;

    /** 归属部门名称 */
    @Excel(name = "归属部门名称")
    private String deptName;

    /** 归属区划编码 */
    @Excel(name = "归属区划编码")
    private String areaCode;

    /** 归属区划名称 */
    @Excel(name = "归属区划名称")
    private String areaName;

    /** 报警人姓名 */
    @Excel(name = "报警人姓名")
    private String reporterName;

    /** 报警人身份证号 */
    @Excel(name = "报警人身份证号")
    private String reporterIdcard;

    /** 报警人电话 */
    @Excel(name = "报警人电话")
    private String reporterPhone;

    /** 接警时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "接警时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date receiveTime;

    /** 接警人姓名 */
    @Excel(name = "接警人姓名")
    private String receiveOfficerName;

    /** 接警人工号 */
    @Excel(name = "接警人工号")
    private String receiveOfficerCode;

    /** 接警部门编码 */
    @Excel(name = "接警部门编码")
    private String receiveDeptCode;

    /** 接警部门名称 */
    @Excel(name = "接警部门名称")
    private String receiveDeptName;

    /** 处警时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "处警时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date handleTime;

    /** 接警人姓名 */
    @Excel(name = "接警人姓名")
    private String handleOfficerName;

    /** 接警人工号 */
    @Excel(name = "接警人工号")
    private String handleOfficerCode;

    /** 处警部门编码 */
    @Excel(name = "处警部门编码")
    private String handleDeptCode;

    /** 处警部门名称 */
    @Excel(name = "处警部门名称")
    private String handleDeptName;

    /** 经度（X） */
    @Excel(name = "经度", readConverterExp = "X=")
    private String lng;

    /** 纬度（Y） */
    @Excel(name = "纬度", readConverterExp = "Y=")
    private String lat;

    /** 是否无效 */
    @Excel(name = "是否无效")
    private Long flagInvalid;

    /** 是否关注 */
    @Excel(name = "是否关注")
    private Long flagTracked;

    /** ETL时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "ETL时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date etlTime;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String ext01;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String ext02;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String ext03;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String ext04;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String ext05;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long flagDel;

    /** 是否显示在大屏 */
    @Excel(name = "是否显示在大屏")
    private Integer showBigscreen;

    /** 信息发布完成 */
    @Excel(name = "信息发布完成")
    private String finishPublish;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCaseCode(String caseCode) 
    {
        this.caseCode = caseCode;
    }

    public String getCaseCode() 
    {
        return caseCode;
    }

    public void setCaseType(String caseType) 
    {
        this.caseType = caseType;
    }

    public String getCaseType() 
    {
        return caseType;
    }

    public void setCaseStatus(String caseStatus) 
    {
        this.caseStatus = caseStatus;
    }

    public String getCaseStatus() 
    {
        return caseStatus;
    }

    public void setCaseLevel(String caseLevel) 
    {
        this.caseLevel = caseLevel;
    }

    public String getCaseLevel() 
    {
        return caseLevel;
    }

    public void setCaseSource(String caseSource) 
    {
        this.caseSource = caseSource;
    }

    public String getCaseSource() 
    {
        return caseSource;
    }

    public void setCaseTime(Date caseTime) 
    {
        this.caseTime = caseTime;
    }

    public Date getCaseTime() 
    {
        return caseTime;
    }

    public void setCaseLocation(String caseLocation) 
    {
        this.caseLocation = caseLocation;
    }

    public String getCaseLocation() 
    {
        return caseLocation;
    }

    public void setCaseDetail(String caseDetail) 
    {
        this.caseDetail = caseDetail;
    }

    public String getCaseDetail() 
    {
        return caseDetail;
    }

    public void setFeedbackDetail(String feedbackDetail) 
    {
        this.feedbackDetail = feedbackDetail;
    }

    public String getFeedbackDetail() 
    {
        return feedbackDetail;
    }

    public void setDeptCode(String deptCode) 
    {
        this.deptCode = deptCode;
    }

    public String getDeptCode() 
    {
        return deptCode;
    }

    public void setDeptName(String deptName) 
    {
        this.deptName = deptName;
    }

    public String getDeptName() 
    {
        return deptName;
    }

    public void setAreaCode(String areaCode) 
    {
        this.areaCode = areaCode;
    }

    public String getAreaCode() 
    {
        return areaCode;
    }

    public void setAreaName(String areaName) 
    {
        this.areaName = areaName;
    }

    public String getAreaName() 
    {
        return areaName;
    }

    public void setReporterName(String reporterName) 
    {
        this.reporterName = reporterName;
    }

    public String getReporterName() 
    {
        return reporterName;
    }

    public void setReporterIdcard(String reporterIdcard) 
    {
        this.reporterIdcard = reporterIdcard;
    }

    public String getReporterIdcard() 
    {
        return reporterIdcard;
    }

    public void setReporterPhone(String reporterPhone) 
    {
        this.reporterPhone = reporterPhone;
    }

    public String getReporterPhone() 
    {
        return reporterPhone;
    }

    public void setReceiveTime(Date receiveTime) 
    {
        this.receiveTime = receiveTime;
    }

    public Date getReceiveTime() 
    {
        return receiveTime;
    }

    public void setReceiveOfficerName(String receiveOfficerName) 
    {
        this.receiveOfficerName = receiveOfficerName;
    }

    public String getReceiveOfficerName() 
    {
        return receiveOfficerName;
    }

    public void setReceiveOfficerCode(String receiveOfficerCode) 
    {
        this.receiveOfficerCode = receiveOfficerCode;
    }

    public String getReceiveOfficerCode() 
    {
        return receiveOfficerCode;
    }

    public void setReceiveDeptCode(String receiveDeptCode) 
    {
        this.receiveDeptCode = receiveDeptCode;
    }

    public String getReceiveDeptCode() 
    {
        return receiveDeptCode;
    }

    public void setReceiveDeptName(String receiveDeptName) 
    {
        this.receiveDeptName = receiveDeptName;
    }

    public String getReceiveDeptName() 
    {
        return receiveDeptName;
    }

    public void setHandleTime(Date handleTime) 
    {
        this.handleTime = handleTime;
    }

    public Date getHandleTime() 
    {
        return handleTime;
    }

    public void setHandleOfficerName(String handleOfficerName) 
    {
        this.handleOfficerName = handleOfficerName;
    }

    public String getHandleOfficerName() 
    {
        return handleOfficerName;
    }

    public void setHandleOfficerCode(String handleOfficerCode) 
    {
        this.handleOfficerCode = handleOfficerCode;
    }

    public String getHandleOfficerCode() 
    {
        return handleOfficerCode;
    }

    public void setHandleDeptCode(String handleDeptCode) 
    {
        this.handleDeptCode = handleDeptCode;
    }

    public String getHandleDeptCode() 
    {
        return handleDeptCode;
    }

    public void setHandleDeptName(String handleDeptName) 
    {
        this.handleDeptName = handleDeptName;
    }

    public String getHandleDeptName() 
    {
        return handleDeptName;
    }

    public void setLng(String lng) 
    {
        this.lng = lng;
    }

    public String getLng() 
    {
        return lng;
    }

    public void setLat(String lat) 
    {
        this.lat = lat;
    }

    public String getLat() 
    {
        return lat;
    }

    public void setFlagInvalid(Long flagInvalid) 
    {
        this.flagInvalid = flagInvalid;
    }

    public Long getFlagInvalid() 
    {
        return flagInvalid;
    }

    public void setFlagTracked(Long flagTracked) 
    {
        this.flagTracked = flagTracked;
    }

    public Long getFlagTracked() 
    {
        return flagTracked;
    }

    public void setEtlTime(Date etlTime) 
    {
        this.etlTime = etlTime;
    }

    public Date getEtlTime() 
    {
        return etlTime;
    }

    public void setExt01(String ext01) 
    {
        this.ext01 = ext01;
    }

    public String getExt01() 
    {
        return ext01;
    }

    public void setExt02(String ext02) 
    {
        this.ext02 = ext02;
    }

    public String getExt02() 
    {
        return ext02;
    }

    public void setExt03(String ext03) 
    {
        this.ext03 = ext03;
    }

    public String getExt03() 
    {
        return ext03;
    }

    public void setExt04(String ext04) 
    {
        this.ext04 = ext04;
    }

    public String getExt04() 
    {
        return ext04;
    }

    public void setExt05(String ext05) 
    {
        this.ext05 = ext05;
    }

    public String getExt05() 
    {
        return ext05;
    }

    public void setFlagDel(Long flagDel) 
    {
        this.flagDel = flagDel;
    }

    public Long getFlagDel() 
    {
        return flagDel;
    }

    public void setShowBigscreen(Integer showBigscreen) 
    {
        this.showBigscreen = showBigscreen;
    }

    public Integer getShowBigscreen() 
    {
        return showBigscreen;
    }

    public void setFinishPublish(String finishPublish)
    {
        this.finishPublish = finishPublish;
    }

    public String getFinishPublish()
    {
        return finishPublish;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("caseCode", getCaseCode())
            .append("caseType", getCaseType())
            .append("caseStatus", getCaseStatus())
            .append("caseLevel", getCaseLevel())
            .append("caseSource", getCaseSource())
            .append("caseTime", getCaseTime())
            .append("caseLocation", getCaseLocation())
            .append("caseDetail", getCaseDetail())
            .append("feedbackDetail", getFeedbackDetail())
            .append("deptCode", getDeptCode())
            .append("deptName", getDeptName())
            .append("areaCode", getAreaCode())
            .append("areaName", getAreaName())
            .append("reporterName", getReporterName())
            .append("reporterIdcard", getReporterIdcard())
            .append("reporterPhone", getReporterPhone())
            .append("receiveTime", getReceiveTime())
            .append("receiveOfficerName", getReceiveOfficerName())
            .append("receiveOfficerCode", getReceiveOfficerCode())
            .append("receiveDeptCode", getReceiveDeptCode())
            .append("receiveDeptName", getReceiveDeptName())
            .append("handleTime", getHandleTime())
            .append("handleOfficerName", getHandleOfficerName())
            .append("handleOfficerCode", getHandleOfficerCode())
            .append("handleDeptCode", getHandleDeptCode())
            .append("handleDeptName", getHandleDeptName())
            .append("lng", getLng())
            .append("lat", getLat())
            .append("flagInvalid", getFlagInvalid())
            .append("flagTracked", getFlagTracked())
            .append("updateTime", getUpdateTime())
            .append("etlTime", getEtlTime())
            .append("remark", getRemark())
            .append("ext01", getExt01())
            .append("ext02", getExt02())
            .append("ext03", getExt03())
            .append("ext04", getExt04())
            .append("ext05", getExt05())
            .append("flagDel", getFlagDel())
            .append("showBigscreen", getShowBigscreen())
            .append("finishPublish", getFinishPublish())
            .toString();
    }
}
