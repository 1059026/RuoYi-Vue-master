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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.overflow.OfWorkflow;
import com.ruoyi.system.service.overflow.IOfWorkflowService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 工作流定义Controller
 * 
 * @author RuoYi-Gen
 * @date 2026-03-10
 */
@RestController
@RequestMapping("/overflow/workflow")
public class OfWorkflowController extends BaseController {
    @Autowired
    private IOfWorkflowService ofWorkflowService;

    /**
     * 查询工作流定义列表
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @GetMapping("/list")
    public TableDataInfo list(OfWorkflow ofWorkflow) {
        startPage();
        List<OfWorkflow> list = ofWorkflowService.selectOfWorkflowList(ofWorkflow);
        return getDataTable(list);
    }

    /**
     * 获取工作流定义详细信息
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(ofWorkflowService.selectOfWorkflowById(id));
    }

    /**
     * 新增工作流定义
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "工作流定义", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OfWorkflow ofWorkflow) {
        return toAjax(ofWorkflowService.insertOfWorkflow(ofWorkflow));
    }

    /**
     * 修改工作流定义
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "工作流定义", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OfWorkflow ofWorkflow) {
        return toAjax(ofWorkflowService.updateOfWorkflow(ofWorkflow));
    }

    /**
     * 删除工作流定义
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @Log(title = "工作流定义", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(ofWorkflowService.deleteOfWorkflowByIds(ids));
    }

    /**
     * 根据类型获取工作流
     */
    @PreAuthorize("@ss.hasPermi('overflow:getOverFlowList:list')")
    @GetMapping(value = "/type/{type}")
    public AjaxResult getInfoByType(@PathVariable("type") String type) {
        return success(ofWorkflowService.selectOfWorkflowByType(type));
    }
}
