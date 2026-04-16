package com.ruoyi.system.service.overflow;

import java.util.List;
import java.util.Map;
import com.ruoyi.system.domain.overflow.OfWorkflowInstance;

/**
 * 工作流实例Service接口
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public interface IOfWorkflowInstanceService 
{
    /**
     * 查询工作流实例
     * 
     * @param id 工作流实例主键
     * @return 工作流实例
     */
    public OfWorkflowInstance selectOfWorkflowInstanceById(Long id);

    /**
     * 查询工作流实例列表
     * 
     * @param ofWorkflowInstance 工作流实例
     * @return 工作流实例集合
     */
    public List<OfWorkflowInstance> selectOfWorkflowInstanceList(OfWorkflowInstance ofWorkflowInstance);

    /**
     * 新增工作流实例
     * 
     * @param ofWorkflowInstance 工作流实例
     * @return 结果
     */
    public int insertOfWorkflowInstance(OfWorkflowInstance ofWorkflowInstance);

    /**
     * 修改工作流实例
     * 
     * @param ofWorkflowInstance 工作流实例
     * @return 结果
     */
    public int updateOfWorkflowInstance(OfWorkflowInstance ofWorkflowInstance);

    /**
     * 批量删除工作流实例
     * 
     * @param ids 需要删除的工作流实例主键集合
     * @return 结果
     */
    public int deleteOfWorkflowInstanceByIds(Long[] ids);

    /**
     * 删除工作流实例信息
     * 
     * @param id 工作流实例主键
     * @return 结果
     */
    public int deleteOfWorkflowInstanceById(Long id);

    /**
     * 启动工作流
     *
     * @param workflowId 工作流定义ID
     * @param variables 启动变量
     * @return 实例ID
     */
    public Long startWorkflow(Long workflowId, Map<String, Object> variables);

    /**
     * 执行任务（完成当前任务并流转到下一节点）
     *
     * @param taskId 任务实例ID
     * @param outputData 任务输出数据
     */
    public void executeTask(Long taskId, Map<String, Object> outputData);

    /**
     * 获取流程实例进度数据
     * @param instanceId 流程实例ID
     * @return 包含流程图和节点状态的Map
     */
    public Map<String, Object> getProgress(Long instanceId);

    /**
     * 结束大屏事件
     * @param eventId 事件ID
     */
    public void finishEvent(Long eventId);
}
