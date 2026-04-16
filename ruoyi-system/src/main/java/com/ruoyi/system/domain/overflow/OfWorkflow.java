package com.ruoyi.system.domain.overflow;

import com.ruoyi.common.core.domain.BaseEntity;

import java.util.Objects;

/**
 * 工作流定义对象 of_workflow
 *
 * @author RuoYi-Gen
 * @date 2026-03-10
 */
public class OfWorkflow extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 流程名称 */
    private String name;

    /** 流程描述 */
    private String description;

    /** 流程图的JSON数据 */
    private String graphData;

    /** 流程类型 */
    private String workflowType;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGraphData() {
        return graphData;
    }

    public void setGraphData(String graphData) {
        this.graphData = graphData;
    }

    public String getWorkflowType() {
        return workflowType;
    }

    public void setWorkflowType(String workflowType) {
        this.workflowType = workflowType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        OfWorkflow that = (OfWorkflow) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(description, that.description) && Objects.equals(graphData, that.graphData) && Objects.equals(workflowType, that.workflowType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), id, name, description, graphData, workflowType);
    }

    @Override
    public String toString() {
        return "OfWorkflow{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", graphData='" + graphData + '\'' +
                ", workflowType='" + workflowType + '\'' +
                '}';
    }
}
