package com.ruoyi.web.controller.system;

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
import com.ruoyi.system.domain.TConfiguration;
import com.ruoyi.system.service.ITConfigurationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

@RestController
@RequestMapping("/system/configuration")
public class TConfigurationController extends BaseController
{
    @Autowired
    private ITConfigurationService tConfigurationService;

    @PreAuthorize("@ss.hasPermi('schemeManage:schemeList:list')")
    @GetMapping("/list")
    public TableDataInfo list(TConfiguration tConfiguration)
    {
        startPage();
        List<TConfiguration> list = tConfigurationService.selectTConfigurationList(tConfiguration);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('schemeManage:schemeList:export')")
    @Log(title = "方案配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TConfiguration tConfiguration)
    {
        List<TConfiguration> list = tConfigurationService.selectTConfigurationList(tConfiguration);
        ExcelUtil<TConfiguration> util = new ExcelUtil<TConfiguration>(TConfiguration.class);
        util.exportExcel(response, list, "方案配置数据");
    }

    @PreAuthorize("@ss.hasPermi('schemeManage:schemeList:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(tConfigurationService.selectTConfigurationById(id));
    }

    @PreAuthorize("@ss.hasPermi('schemeManage:schemeList:add')")
    @Log(title = "方案配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TConfiguration tConfiguration)
    {
        return toAjax(tConfigurationService.insertTConfiguration(tConfiguration));
    }

    @PreAuthorize("@ss.hasPermi('schemeManage:schemeList:edit')")
    @Log(title = "方案配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TConfiguration tConfiguration)
    {
        return toAjax(tConfigurationService.updateTConfiguration(tConfiguration));
    }

    @PreAuthorize("@ss.hasPermi('schemeManage:schemeList:remove')")
    @Log(title = "方案配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tConfigurationService.deleteTConfigurationByIds(ids));
    }
}