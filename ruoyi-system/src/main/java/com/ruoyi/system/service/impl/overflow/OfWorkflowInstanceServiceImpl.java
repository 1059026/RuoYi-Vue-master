package com.ruoyi.system.service.impl.overflow;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.exception.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.domain.TCaseToday;
import com.ruoyi.system.service.ITCaseTodayService;
import com.ruoyi.system.domain.overflow.OfTaskInstance;
import com.ruoyi.system.domain.overflow.OfWorkflow;
import com.ruoyi.system.mapper.overflow.OfTaskInstanceMapper;
import com.ruoyi.system.mapper.overflow.OfWorkflowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.overflow.OfWorkflowInstanceMapper;
import com.ruoyi.system.domain.overflow.OfWorkflowInstance;
import com.ruoyi.system.service.overflow.IOfWorkflowInstanceService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 工作流实例Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
@Service
public class OfWorkflowInstanceServiceImpl implements IOfWorkflowInstanceService 
{
    @Autowired
    private OfWorkflowInstanceMapper ofWorkflowInstanceMapper;

    @Autowired
    private OfWorkflowMapper ofWorkflowMapper;

    @Autowired
    private OfTaskInstanceMapper ofTaskInstanceMapper;

    @Autowired
    private ITCaseTodayService tCaseTodayService;

    /**
     * 查询工作流实例
     * 
     * @param id 工作流实例主键
     * @return 工作流实例
     */
    @Override
    public OfWorkflowInstance selectOfWorkflowInstanceById(Long id)
    {
        return ofWorkflowInstanceMapper.selectOfWorkflowInstanceById(id);
    }

    /**
     * 查询工作流实例列表
     * 
     * @param ofWorkflowInstance 工作流实例
     * @return 工作流实例
     */
    @Override
    public List<OfWorkflowInstance> selectOfWorkflowInstanceList(OfWorkflowInstance ofWorkflowInstance)
    {
        return ofWorkflowInstanceMapper.selectOfWorkflowInstanceList(ofWorkflowInstance);
    }

    /**
     * 新增工作流实例
     * 
     * @param ofWorkflowInstance 工作流实例
     * @return 结果
     */
    @Override
    public int insertOfWorkflowInstance(OfWorkflowInstance ofWorkflowInstance)
    {
        ofWorkflowInstance.setCreateTime(DateUtils.getNowDate());
        return ofWorkflowInstanceMapper.insertOfWorkflowInstance(ofWorkflowInstance);
    }

    /**
     * 修改工作流实例
     * 
     * @param ofWorkflowInstance 工作流实例
     * @return 结果
     */
    @Override
    public int updateOfWorkflowInstance(OfWorkflowInstance ofWorkflowInstance)
    {
        ofWorkflowInstance.setUpdateTime(DateUtils.getNowDate());
        return ofWorkflowInstanceMapper.updateOfWorkflowInstance(ofWorkflowInstance);
    }

    /**
     * 批量删除工作流实例
     * 
     * @param ids 需要删除的工作流实例主键
     * @return 结果
     */
    @Override
    public int deleteOfWorkflowInstanceByIds(Long[] ids)
    {
        return ofWorkflowInstanceMapper.deleteOfWorkflowInstanceByIds(ids);
    }

    /**
     * 删除工作流实例信息
     * 
     * @param id 工作流实例主键
     * @return 结果
     */
    @Override
    public int deleteOfWorkflowInstanceById(Long id)
    {
        return ofWorkflowInstanceMapper.deleteOfWorkflowInstanceById(id);
    }

    /**
     * 启动工作流
     *
     * @param workflowId 工作流定义ID
     * @param variables 启动变量
     * @return 实例ID
     */
    @Override
    @Transactional
    public Long startWorkflow(Long workflowId, Map<String, Object> variables) {
        // 1. 获取流程定义
        OfWorkflow workflow = ofWorkflowMapper.selectOfWorkflowById(workflowId);
        if (workflow == null) {
            throw new ServiceException("流程定义不存在");
        }

        // 2. 解析流程图数据
        String graphData = workflow.getGraphData();
        if (graphData == null || graphData.isEmpty()) {
            throw new ServiceException("流程图数据为空");
        }
        JSONObject graph = JSON.parseObject(graphData);
        JSONArray nodes = graph.getJSONArray("nodes");
        JSONArray edges = graph.getJSONArray("edges");

        // 3. 找到开始节点
        JSONObject startNode = null;
        for (int i = 0; i < nodes.size(); i++) {
            JSONObject node = nodes.getJSONObject(i);
            if ("start".equals(node.getString("type"))) {
                startNode = node;
                break;
            }
        }
        if (startNode == null) {
            throw new ServiceException("流程未定义开始节点");
        }

        // 4. 创建流程实例
        OfWorkflowInstance instance = new OfWorkflowInstance();
        instance.setWorkflowId(workflowId);
        instance.setStatus("RUNNING");
        // 提取 businessKey
        if (variables != null && variables.containsKey("businessKey")) {
            Object businessKeyObj = variables.get("businessKey");
            if (businessKeyObj instanceof Long) {
                instance.setBusinessKey((Long) businessKeyObj);
            } else if (businessKeyObj instanceof String) {
                try {
                    instance.setBusinessKey(Long.parseLong((String) businessKeyObj));
                } catch (NumberFormatException e) {
                    // 忽略或记录日志
                }
            } else if (businessKeyObj instanceof Integer) {
                instance.setBusinessKey(((Integer) businessKeyObj).longValue());
            }
        }
        instance.setCreateBy(SecurityUtils.getUsername());
        instance.setCreateTime(new Date());
        ofWorkflowInstanceMapper.insertOfWorkflowInstance(instance);

        // 5. 找到开始节点连接的下一个节点
        JSONObject nextNode = findNextNode(startNode.getString("id"), nodes, edges, variables);

        if (nextNode != null) {
            createTaskInstance(instance.getId(), nextNode, variables);
        } else {
            // 如果开始节点后没有节点，流程直接结束
            instance.setStatus("COMPLETED");
            instance.setUpdateTime(new Date());
            ofWorkflowInstanceMapper.updateOfWorkflowInstance(instance);
        }

        return instance.getId();
    }

    /**
     * 执行任务
     */
    @Override
    @Transactional
    public void executeTask(Long taskId, Map<String, Object> outputData) {
        executeTaskInternal(taskId, outputData);
    }

    private void executeTaskInternal(Long taskId, Map<String, Object> outputData)
    {
        // 1. 获取当前任务实例
        OfTaskInstance currentTask = ofTaskInstanceMapper.selectOfTaskInstanceById(taskId);
        if (currentTask == null) {
            throw new ServiceException("任务不存在");
        }
        if (!"PENDING".equals(currentTask.getStatus())) {
            throw new ServiceException("任务不处于待处理状态");
        }




        if (currentTask.getAssignee() != null && "approval".equals(currentTask.getNodeType())) {
            Long currentUserId = SecurityUtils.getUserId();
            if (currentUserId == null || !currentTask.getAssignee().equals(currentUserId)) {
                throw new ServiceException("无权处理该审批任务");
            }
        }

        // 2. 更新当前任务状态
        currentTask.setStatus("COMPLETED");
        currentTask.setEndTime(new Date());
        if (outputData != null) {
            currentTask.setOutputData(JSON.toJSONString(outputData));
        }
        ofTaskInstanceMapper.updateOfTaskInstance(currentTask);

        // 3. 获取流程实例和定义
        OfWorkflowInstance instance = ofWorkflowInstanceMapper.selectOfWorkflowInstanceById(currentTask.getInstanceId());
        OfWorkflow workflow = ofWorkflowMapper.selectOfWorkflowById(instance.getWorkflowId());
        
        JSONObject graph = JSON.parseObject(workflow.getGraphData());
        JSONArray nodes = graph.getJSONArray("nodes");
        JSONArray edges = graph.getJSONArray("edges");

        // 4. 找到下一个节点
        JSONObject nextNode = findNextNode(currentTask.getNodeIdRef(), nodes, edges, outputData);

        if (nextNode != null) {
            // 5. 创建下一个任务
            // 将上一个任务的输出作为下一个任务的输入
            createTaskInstance(instance.getId(), nextNode, outputData);
        } else {
            // 6. 如果没有后续节点，流程结束
            instance.setStatus("COMPLETED");
            instance.setUpdateTime(new Date());
            ofWorkflowInstanceMapper.updateOfWorkflowInstance(instance);
        }
    }

    /**
     * 获取流程进度
     */
    @Override
    public Map<String, Object> getProgress(Long instanceId) {
        // 1. 获取实例信息
        OfWorkflowInstance instance = ofWorkflowInstanceMapper.selectOfWorkflowInstanceById(instanceId);
        if (instance == null) {
            throw new ServiceException("流程实例不存在");
        }

        // 2. 获取流程定义（包含图数据）
        OfWorkflow workflow = ofWorkflowMapper.selectOfWorkflowById(instance.getWorkflowId());
        
        // 3. 获取所有任务历史
        OfTaskInstance taskQuery = new OfTaskInstance();
        taskQuery.setInstanceId(instanceId);
        List<OfTaskInstance> taskList = ofTaskInstanceMapper.selectOfTaskInstanceList(taskQuery);

        // 4. 组装数据
        Map<String, Object> result = new HashMap<>();
        result.put("graphData", JSON.parseObject(workflow.getGraphData()));
        
        // 提取已完成和进行中的节点ID
        Map<String, String> nodeStatus = new HashMap<>();
        for (OfTaskInstance task : taskList) {
            if ("COMPLETED".equals(task.getStatus())) {
                nodeStatus.put(task.getNodeIdRef(), "completed");
            } else if ("PENDING".equals(task.getStatus())) {
                nodeStatus.put(task.getNodeIdRef(), "active");
            }
        }
        result.put("nodeStatus", nodeStatus);
        
        return result;
    }

    // 辅助方法：查找下一个节点
    private JSONObject findNextNode(String currentNodeId, JSONArray nodes, JSONArray edges, Map<String, Object> outputData) {
        // 获取当前节点的输出结果，例如 "pass" 或 "reject"
        String result = outputData != null ? (String) outputData.get("result") : null;

        for (int i = 0; i < edges.size(); i++) {
            JSONObject edge = edges.getJSONObject(i);
            if (currentNodeId.equals(edge.getString("sourceNodeId"))) {
                // 检查连线是否配置了条件
                String condition = null;
                if (edge.containsKey("properties")) {
                    condition = edge.getJSONObject("properties").getString("condition");
                }

                // 如果连线有条件，必须匹配输出结果
                if (condition != null && !condition.isEmpty()) {
                    if (result == null || !condition.equals(result)) {
                        continue; // 条件不匹配，跳过这条线
                    }
                }
                // 如果连线没有条件，或者条件匹配成功，则认为是下一条线（默认走无条件线作为兜底）
                
                String targetNodeId = edge.getString("targetNodeId");
                // 查找目标节点信息
                for (int j = 0; j < nodes.size(); j++) {
                    JSONObject node = nodes.getJSONObject(j);
                    if (targetNodeId.equals(node.getString("id"))) {
                        return node;
                    }
                }
            }
        }
        return null;
    }

    // 辅助方法：创建任务实例
    private void createTaskInstance(Long instanceId, JSONObject nodeInfo, Map<String, Object> inputData) {
        OfTaskInstance task = new OfTaskInstance();
        task.setInstanceId(instanceId);
        task.setNodeIdRef(nodeInfo.getString("id"));
        task.setNodeType(nodeInfo.getString("type"));
        
        // 从节点属性中提取业务类型
        if ("task".equals(task.getNodeType()) && nodeInfo.containsKey("properties")) {
            JSONObject props = nodeInfo.getJSONObject("properties");
            if (props.containsKey("nodeType")) {
                task.setNodeType(props.getString("nodeType"));
            }
            // 提取审批人/处理人信息
            if (props.containsKey("approver") && props.getString("approver") != null && !props.getString("approver").isEmpty()) {
                try {
                    task.setAssignee(Long.parseLong(props.getString("approver")));
                } catch (NumberFormatException e) {
                    // 忽略格式错误
                }
            }
        }
        
        task.setStatus("PENDING");
        task.setStartTime(new Date());
        if (inputData != null) {
            task.setInputData(JSON.toJSONString(inputData));
        }
        ofTaskInstanceMapper.insertOfTaskInstance(task);

        // 如果是显示大屏节点，立即更新事件状态并自动推进
        if ("screen_display".equals(task.getNodeType())) {
            OfWorkflowInstance instance = ofWorkflowInstanceMapper.selectOfWorkflowInstanceById(instanceId);
            if (instance != null && instance.getBusinessKey() != null) {
                TCaseToday caseToday = new TCaseToday();
                caseToday.setId(instance.getBusinessKey());
                caseToday.setShowBigscreen(1); // 1 for true
                tCaseTodayService.updateTCaseToday(caseToday);
            }
            executeTaskInternal(task.getId(), new HashMap<>());
        }
        //打印task.getNodeType()
        System.out.println("task.getNodeType() = " + task.getNodeType());
        

    }

    @Override
    public void finishEvent(Long eventId) {
        TCaseToday caseToday = new TCaseToday();
        caseToday.setId(eventId);
        caseToday.setShowBigscreen(0); // 0 for false
        caseToday.setCaseStatus("3"); // 3 for "事件已处理结束"
        tCaseTodayService.updateTCaseToday(caseToday);
    }
}
