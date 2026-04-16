package com.ruoyi.system.domain.overflow;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 任务实例对象 of_task_instance
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public class OfTaskInstance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 任务ID */
    private Long id;

    /** 关联的工作流实例ID */
    private Long instanceId;

    /** 对应流程图中的节点ID */
    private String nodeIdRef;

    /** 节点业务类型 */
    private String nodeType;

    /** 任务状态 */
    private String status;

    /** 任务执行的输入数据 */
    private String inputData;

    /** 任务执行的输出数据 */
    private String outputData;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 受让人/审批人ID */
    private Long assignee;

    /** 受让人/审批人姓名 */
    private String assigneeName;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setInstanceId(Long instanceId) 
    {
        this.instanceId = instanceId;
    }

    public Long getInstanceId() 
    {
        return instanceId;
    }
    public void setNodeIdRef(String nodeIdRef) 
    {
        this.nodeIdRef = nodeIdRef;
    }

    public String getNodeIdRef() 
    {
        return nodeIdRef;
    }
    public void setNodeType(String nodeType) 
    {
        this.nodeType = nodeType;
    }

    public String getNodeType() 
    {
        return nodeType;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setInputData(String inputData) 
    {
        this.inputData = inputData;
    }

    public String getInputData() 
    {
        return inputData;
    }
    public void setOutputData(String outputData) 
    {
        this.outputData = outputData;
    }

    public String getOutputData() 
    {
        return outputData;
    }
    public void setStartTime(Date startTime) 
    {
        this.startTime = startTime;
    }

    public Date getStartTime() 
    {
        return startTime;
    }
    public void setEndTime(Date endTime) 
    {
        this.endTime = endTime;
    }

    public Date getEndTime() 
    {
        return endTime;
    }
    public void setAssignee(Long assignee) 
    {
        this.assignee = assignee;
    }

    public Long getAssignee() 
    {
        return assignee;
    }
    public void setAssigneeName(String assigneeName) 
    {
        this.assigneeName = assigneeName;
    }

    public String getAssigneeName() 
    {
        return assigneeName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("instanceId", getInstanceId())
            .append("nodeIdRef", getNodeIdRef())
            .append("nodeType", getNodeType())
            .append("status", getStatus())
            .append("inputData", getInputData())
            .append("outputData", getOutputData())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("assignee", getAssignee())
            .append("assigneeName", getAssigneeName())
            .toString();
    }
}
