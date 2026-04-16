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
import com.ruoyi.system.domain.overflow.BaseDept;
import com.ruoyi.system.service.overflow.IBaseDeptService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 机构Controller
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
@RestController
@RequestMapping("/overflow/baseDept")
public class BaseDeptController extends BaseController
{
    @Autowired
    private IBaseDeptService baseDeptService;

    /**
     * 查询机构列表
     */
    @GetMapping("/list")
    public TableDataInfo list(BaseDept baseDept)
    {
        startPage();
        List<BaseDept> list = baseDeptService.selectBaseDeptList(baseDept);
        return getDataTable(list);
    }

    /**
     * 导出机构列表
     */
    @Log(title = "机构", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseDept baseDept)
    {
        List<BaseDept> list = baseDeptService.selectBaseDeptList(baseDept);
        ExcelUtil<BaseDept> util = new ExcelUtil<BaseDept>(BaseDept.class);
        util.exportExcel(response, list, "机构数据");
    }

    /**
     * 获取机构详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(baseDeptService.selectBaseDeptById(id));
    }

    /**
     * 新增机构
     */
    @Log(title = "机构", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseDept baseDept)
    {
        return toAjax(baseDeptService.insertBaseDept(baseDept));
    }

    /**
     * 修改机构
     */
    @Log(title = "机构", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseDept baseDept)
    {
        return toAjax(baseDeptService.updateBaseDept(baseDept));
    }

    /**
     * 删除机构
     */
    @Log(title = "机构", businessType = BusinessType.DELETE)
	@DeleteMapping(value = "/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(baseDeptService.deleteBaseDeptByIds(ids));
    }
}
