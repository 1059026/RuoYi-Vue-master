package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class TConfiguration extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    @Excel(name = "方案编码")
    private String configCode;

    @Excel(name = "适配事件类型")
    private String adaptedCase;

    @Excel(name = "方案名称")
    private String configName;

    @Excel(name = "匹配部门编码")
    private String deptCodes;

    @Excel(name = "匹配部门名称")
    private String deptNames;

    @Excel(name = "匹配物资类型")
    private String thingsTypes;

    @Excel(name = "匹配物资类型名称")
    private String thingsTypeNames;

    @Excel(name = "应急处置建议")
    private String emergencySuggestion;

    @Excel(name = "排序值")
    private Integer sort;

    @Excel(name = "备注")
    private String remark;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updateTime;

    @Excel(name = "删除标记")
    private Integer flagDel;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setConfigCode(String configCode)
    {
        this.configCode = configCode;
    }

    public String getConfigCode()
    {
        return configCode;
    }

    public void setAdaptedCase(String adaptedCase)
    {
        this.adaptedCase = adaptedCase;
    }

    public String getAdaptedCase()
    {
        return adaptedCase;
    }

    public void setConfigName(String configName)
    {
        this.configName = configName;
    }

    public String getConfigName()
    {
        return configName;
    }

    public void setDeptCodes(String deptCodes)
    {
        this.deptCodes = deptCodes;
    }

    public String getDeptCodes()
    {
        return deptCodes;
    }

    public void setDeptNames(String deptNames)
    {
        this.deptNames = deptNames;
    }

    public String getDeptNames()
    {
        return deptNames;
    }

    public void setThingsTypes(String thingsTypes)
    {
        this.thingsTypes = thingsTypes;
    }

    public String getThingsTypes()
    {
        return thingsTypes;
    }

    public void setThingsTypeNames(String thingsTypeNames)
    {
        this.thingsTypeNames = thingsTypeNames;
    }

    public String getThingsTypeNames()
    {
        return thingsTypeNames;
    }

    public void setEmergencySuggestion(String emergencySuggestion)
    {
        this.emergencySuggestion = emergencySuggestion;
    }

    public String getEmergencySuggestion()
    {
        return emergencySuggestion;
    }

    public void setSort(Integer sort)
    {
        this.sort = sort;
    }

    public Integer getSort()
    {
        return sort;
    }

    public void setRemark(String remark)
    {
        this.remark = remark;
    }

    public String getRemark()
    {
        return remark;
    }

    public void setCreateTime(Date createTime)
    {
        this.createTime = createTime;
    }

    public Date getCreateTime()
    {
        return createTime;
    }

    public void setUpdateTime(Date updateTime)
    {
        this.updateTime = updateTime;
    }

    public Date getUpdateTime()
    {
        return updateTime;
    }

    public void setFlagDel(Integer flagDel)
    {
        this.flagDel = flagDel;
    }

    public Integer getFlagDel()
    {
        return flagDel;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("configCode", getConfigCode())
            .append("adaptedCase", getAdaptedCase())
            .append("configName", getConfigName())
            .append("deptCodes", getDeptCodes())
            .append("deptNames", getDeptNames())
            .append("thingsTypes", getThingsTypes())
            .append("thingsTypeNames", getThingsTypeNames())
            .append("emergencySuggestion", getEmergencySuggestion())
            .append("sort", getSort())
            .append("remark", getRemark())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("flagDel", getFlagDel())
            .toString();
    }
}