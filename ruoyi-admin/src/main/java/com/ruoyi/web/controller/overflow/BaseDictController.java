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
import com.ruoyi.system.domain.overflow.BaseDict;
import com.ruoyi.system.service.overflow.IBaseDictService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 字典Controller
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
@RestController
@RequestMapping("/overflow/baseDict")
public class BaseDictController extends BaseController
{
    @Autowired
    private IBaseDictService baseDictService;

    /**
     * 查询字典列表
     */
    @GetMapping("/list")
    public TableDataInfo list(BaseDict baseDict)
    {
        startPage();
        List<BaseDict> list = baseDictService.selectBaseDictList(baseDict);
        return getDataTable(list);
    }

    /**
     * 导出字典列表
     */
    @Log(title = "字典", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseDict baseDict)
    {
        List<BaseDict> list = baseDictService.selectBaseDictList(baseDict);
        ExcelUtil<BaseDict> util = new ExcelUtil<BaseDict>(BaseDict.class);
        util.exportExcel(response, list, "字典数据");
    }

    /**
     * 获取字典详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(baseDictService.selectBaseDictById(id));
    }

    /**
     * 新增字典
     */
    @Log(title = "字典", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseDict baseDict)
    {
        return toAjax(baseDictService.insertBaseDict(baseDict));
    }

    /**
     * 修改字典
     */
    @Log(title = "字典", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseDict baseDict)
    {
        return toAjax(baseDictService.updateBaseDict(baseDict));
    }

    /**
     * 删除字典
     */
    @Log(title = "字典", businessType = BusinessType.DELETE)
	@DeleteMapping(value = "/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(baseDictService.deleteBaseDictByIds(ids));
    }
}
