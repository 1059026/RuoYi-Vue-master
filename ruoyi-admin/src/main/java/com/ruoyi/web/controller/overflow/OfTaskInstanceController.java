package com.ruoyi.web.controller.overflow;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.overflow.OfTaskInstance;
import com.ruoyi.system.service.overflow.IOfTaskInstanceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

import java.util.Map;
import java.util.HashMap;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;

/**
 * 任务实例Controller
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
@RestController
@RequestMapping("/overflow/taskInstance")
public class OfTaskInstanceController extends BaseController
{
    @Autowired
    private IOfTaskInstanceService ofTaskInstanceService;

    /**
     * 查询任务实例列表
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @GetMapping("/list")
    public TableDataInfo list(OfTaskInstance ofTaskInstance)
    {
        startPage();
        List<OfTaskInstance> list = ofTaskInstanceService.selectOfTaskInstanceList(ofTaskInstance);
        return getDataTable(list);
    }

    /**
     * 查询我的待办任务
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @GetMapping("/myPendingTasks")
    public TableDataInfo myPendingTasks()
    {
        startPage();
        Long userId = SecurityUtils.getUserId();
        List<Map<String, Object>> list = ofTaskInstanceService.selectMyPendingTasks(userId);
        return getDataTable(list);
    }

    /**
     * 按节点类型查询历史平均耗时（毫秒）
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @GetMapping("/averageDuration")
    public AjaxResult averageDuration(@RequestParam("nodeType") String nodeType)
    {
        if (StringUtils.isEmpty(nodeType))
        {
            return AjaxResult.error("nodeType不能为空");
        }
        Long averageDurationMillis = ofTaskInstanceService.selectAverageDurationMillisByNodeType(nodeType);
        Map<String, Object> data = new HashMap<>();
        data.put("averageDurationMillis", averageDurationMillis == null ? 0L : averageDurationMillis);
        return AjaxResult.success("查询成功", data);
    }

    /**
     * 导出任务实例列表
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "任务实例", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OfTaskInstance ofTaskInstance)
    {
        List<OfTaskInstance> list = ofTaskInstanceService.selectOfTaskInstanceList(ofTaskInstance);
        ExcelUtil<OfTaskInstance> util = new ExcelUtil<OfTaskInstance>(OfTaskInstance.class);
        util.exportExcel(response, list, "任务实例数据");
    }

    /**
     * 获取任务实例详细信息
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(ofTaskInstanceService.selectOfTaskInstanceById(id));
    }

    /**
     * 新增任务实例
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "任务实例", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OfTaskInstance ofTaskInstance)
    {
        return toAjax(ofTaskInstanceService.insertOfTaskInstance(ofTaskInstance));
    }

    /**
     * 修改任务实例
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "任务实例", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OfTaskInstance ofTaskInstance)
    {
        return toAjax(ofTaskInstanceService.updateOfTaskInstance(ofTaskInstance));
    }

    /**
     * 删除任务实例
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "任务实例", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(ofTaskInstanceService.deleteOfTaskInstanceByIds(ids));
    }
}
