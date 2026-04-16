package com.ruoyi.web.controller.overflow;

import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.overflow.OfWorkflowInstance;
import com.ruoyi.system.domain.overflow.OfTaskInstance;
import com.ruoyi.system.service.overflow.IOfWorkflowInstanceService;
import com.ruoyi.system.service.overflow.IOfTaskInstanceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;

/**
 * 工作流实例Controller
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
@RestController
@RequestMapping("/overflow/workflowInstance")
public class OfWorkflowInstanceController extends BaseController
{
    @Autowired
    private IOfWorkflowInstanceService ofWorkflowInstanceService;

    @Autowired
    private IOfTaskInstanceService ofTaskInstanceService;

    /**
     * 查询工作流实例列表
     */
    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(OfWorkflowInstance ofWorkflowInstance)
    {
        startPage();
        List<OfWorkflowInstance> list = ofWorkflowInstanceService.selectOfWorkflowInstanceList(ofWorkflowInstance);
        return getDataTable(list);
    }

    /**
     * 导出工作流实例列表
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "工作流实例", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OfWorkflowInstance ofWorkflowInstance)
    {
        List<OfWorkflowInstance> list = ofWorkflowInstanceService.selectOfWorkflowInstanceList(ofWorkflowInstance);
        ExcelUtil<OfWorkflowInstance> util = new ExcelUtil<OfWorkflowInstance>(OfWorkflowInstance.class);
        util.exportExcel(response, list, "工作流实例数据");
    }

    /**
     * 获取工作流实例详细信息
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(ofWorkflowInstanceService.selectOfWorkflowInstanceById(id));
    }

    /**
     * 新增工作流实例
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "工作流实例", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OfWorkflowInstance ofWorkflowInstance)
    {
        return toAjax(ofWorkflowInstanceService.insertOfWorkflowInstance(ofWorkflowInstance));
    }

    /**
     * 修改工作流实例
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "工作流实例", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OfWorkflowInstance ofWorkflowInstance)
    {
        return toAjax(ofWorkflowInstanceService.updateOfWorkflowInstance(ofWorkflowInstance));
    }

    /**
     * 删除工作流实例
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "工作流实例", businessType = BusinessType.DELETE)
	@DeleteMapping(value = "/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(ofWorkflowInstanceService.deleteOfWorkflowInstanceByIds(ids));
    }

    /**
     * 启动工作流
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "工作流实例", businessType = BusinessType.OTHER)
    @PostMapping("/start/{workflowId}")
    public AjaxResult startWorkflow(@PathVariable("workflowId") Long workflowId, @RequestBody(required = false) Map<String, Object> variables)
    {
        return AjaxResult.success(ofWorkflowInstanceService.startWorkflow(workflowId, variables));
    }

    /**
     * 执行任务
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "工作流实例", businessType = BusinessType.OTHER)
    @PostMapping("/execute/{taskId}")
    public AjaxResult executeTask(@PathVariable("taskId") Long taskId, @RequestBody(required = false) Map<String, Object> outputData)
    {
        ofWorkflowInstanceService.executeTask(taskId, outputData);
        return AjaxResult.success();
    }

    @Anonymous
    @Log(title = "工作流实例", businessType = BusinessType.OTHER)
    @PostMapping("/executeByEventId/{eventId}")
    public AjaxResult executeByEventId(@PathVariable("eventId") Long eventId, @RequestBody(required = false) Map<String, Object> outputData)
    {
        if (eventId == null)
        {
            throw new ServiceException("eventId不能为空");
        }

        OfWorkflowInstance instanceQuery = new OfWorkflowInstance();
        instanceQuery.setBusinessKey(eventId);
        instanceQuery.setStatus("RUNNING");
        List<OfWorkflowInstance> instances = ofWorkflowInstanceService.selectOfWorkflowInstanceList(instanceQuery);
        if (instances == null || instances.isEmpty())
        {
            throw new ServiceException("未找到运行中的流程实例");
        }

        OfWorkflowInstance instance = instances.stream()
                .max(Comparator
                        .comparing(OfWorkflowInstance::getCreateTime, Comparator.nullsLast(Date::compareTo))
                        .thenComparing(OfWorkflowInstance::getId, Comparator.nullsLast(Long::compareTo)))
                .orElseThrow(() -> new ServiceException("未找到运行中的流程实例"));

        OfTaskInstance pendingTask = findFirstPendingTask(instance.getId());
        if (pendingTask == null)
        {
            throw new ServiceException("未找到待办任务");
        }

        if (pendingTask.getAssignee() != null && "approval".equals(pendingTask.getNodeType()))
        {
            throw new ServiceException("当前任务审批中，请先通过任务审批再执行该操作");
        }

        Long executedTaskId = pendingTask.getId();
        ofWorkflowInstanceService.executeTask(executedTaskId, outputData);

        OfTaskInstance nextPendingTask = findFirstPendingTask(instance.getId());
        Map<String, Object> result = new HashMap<>();
        result.put("instanceId", instance.getId());
        result.put("executedTaskId", executedTaskId);
        result.put("nextPendingTaskId", nextPendingTask != null ? nextPendingTask.getId() : null);
        result.put("nextPendingTaskNodeType", nextPendingTask != null ? nextPendingTask.getNodeType() : null);
        return AjaxResult.success(result);
    }

    private OfTaskInstance findFirstPendingTask(Long instanceId)
    {
        if (instanceId == null)
        {
            return null;
        }

        OfTaskInstance taskQuery = new OfTaskInstance();
        taskQuery.setInstanceId(instanceId);
        taskQuery.setStatus("PENDING");
        List<OfTaskInstance> tasks = ofTaskInstanceService.selectOfTaskInstanceList(taskQuery);
        if (tasks == null || tasks.isEmpty())
        {
            return null;
        }

        return tasks.stream()
                .min(Comparator
                        .comparing(OfTaskInstance::getStartTime, Comparator.nullsLast(Date::compareTo))
                        .thenComparing(OfTaskInstance::getId, Comparator.nullsLast(Long::compareTo)))
                .orElse(tasks.get(0));
    }

    /**
     * 获取流程进度
     */
    // @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Anonymous
    @GetMapping("/progress/{instanceId}")
    public AjaxResult getProgress(@PathVariable("instanceId") Long instanceId)
    {
        return AjaxResult.success(ofWorkflowInstanceService.getProgress(instanceId));
    }

    /**
     * 结束大屏事件
     */
    @Anonymous
    @Log(title = "结束大屏事件", businessType = BusinessType.UPDATE)
    @GetMapping("/finish/{eventId}")
    public AjaxResult finishEvent(@PathVariable("eventId") Long eventId)
    {
        ofWorkflowInstanceService.finishEvent(eventId);
        return AjaxResult.success();
    }
}
