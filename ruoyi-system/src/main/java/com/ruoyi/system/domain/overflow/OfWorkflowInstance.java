package com.ruoyi.system.domain.overflow;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 工作流实例对象 of_workflow_instance
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public class OfWorkflowInstance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 实例ID */
    private Long id;

    /** 关联的工作流定义ID */
    private Long workflowId;

    /** 实例状态 (RUNNING, COMPLETED, FAILED, PAUSED) */
    private String status;

    /** 业务主键 */
    private Long businessKey;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setWorkflowId(Long workflowId) 
    {
        this.workflowId = workflowId;
    }

    public Long getWorkflowId() 
    {
        return workflowId;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setBusinessKey(Long businessKey) 
    {
        this.businessKey = businessKey;
    }

    public Long getBusinessKey() 
    {
        return businessKey;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("workflowId", getWorkflowId())
            .append("businessKey", getBusinessKey())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
