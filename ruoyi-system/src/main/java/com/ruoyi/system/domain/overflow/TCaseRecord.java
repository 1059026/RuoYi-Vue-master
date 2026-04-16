package com.ruoyi.system.domain.overflow;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 应急事件处理过程记录对象 t_case_record
 * 
 * @author ruoyi
 */
public class TCaseRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 日志主键ID，自增 */
    private Long id;

    /** 事件id */
    @Excel(name = "事件id")
    private Integer caseId;

    /** 处理时间戳（精确到秒） */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "处理时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date handleTime;

    /** 事件处理内容/处置节点 */
    @Excel(name = "事件处理内容/处置节点")
    private String handleContent;

    /** 操作人员（可选） */
    @Excel(name = "操作人员")
    private String operator;

    /** 任务耗时（秒） */
    private Long durationSeconds;

    /** 任务耗时描述（格式化后） */
    private String durationDesc;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    
    public void setCaseId(Integer caseId) 
    {
        this.caseId = caseId;
    }

    public Integer getCaseId() 
    {
        return caseId;
    }
    
    public void setHandleTime(Date handleTime) 
    {
        this.handleTime = handleTime;
    }

    public Date getHandleTime() 
    {
        return handleTime;
    }
    
    public void setHandleContent(String handleContent) 
    {
        this.handleContent = handleContent;
    }

    public String getHandleContent() 
    {
        return handleContent;
    }
    
    public void setOperator(String operator) 
    {
        this.operator = operator;
    }

    public String getOperator() 
    {
        return operator;
    }

    public Long getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(Long durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public String getDurationDesc() {
        return durationDesc;
    }

    public void setDurationDesc(String durationDesc) {
        this.durationDesc = durationDesc;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("caseId", getCaseId())
            .append("handleTime", getHandleTime())
            .append("handleContent", getHandleContent())
            .append("operator", getOperator())
            .append("createTime", getCreateTime())
            .toString();
    }
}
