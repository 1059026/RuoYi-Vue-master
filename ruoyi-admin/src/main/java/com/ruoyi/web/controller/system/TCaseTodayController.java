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
import com.ruoyi.system.domain.TCaseToday;
import com.ruoyi.system.service.ITCaseTodayService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 今日事件记录Controller
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
@RestController
@RequestMapping("/system/today")
public class TCaseTodayController extends BaseController
{
    @Autowired
    private ITCaseTodayService tCaseTodayService;

    /**
     * 查询今日事件记录列表
     */
    @PreAuthorize("@ss.hasPermi('eventManage:caseList:list')")
    @GetMapping("/list")
    public TableDataInfo list(TCaseToday tCaseToday)
    {
        startPage();
        List<TCaseToday> list = tCaseTodayService.selectTCaseTodayList(tCaseToday);
        return getDataTable(list);
    }

    /**
     * 导出今日事件记录列表
     */
    @PreAuthorize("@ss.hasPermi('eventManage:caseList:list')")
    @Log(title = "今日事件记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TCaseToday tCaseToday)
    {
        List<TCaseToday> list = tCaseTodayService.selectTCaseTodayList(tCaseToday);
        ExcelUtil<TCaseToday> util = new ExcelUtil<TCaseToday>(TCaseToday.class);
        util.exportExcel(response, list, "今日事件记录数据");
    }

    /**
     * 获取今日事件记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('eventManage:caseList:list')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(tCaseTodayService.selectTCaseTodayById(id));
    }

    /**
     * 新增今日事件记录
     */
    @PreAuthorize("@ss.hasPermi('eventManage:caseList:list')")
    @Log(title = "今日事件记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TCaseToday tCaseToday)
    {
        return toAjax(tCaseTodayService.insertTCaseToday(tCaseToday));
    }

    /**
     * 修改今日事件记录
     */
    @PreAuthorize("@ss.hasPermi('eventManage:caseList:list')")
    @Log(title = "今日事件记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TCaseToday tCaseToday)
    {
        return toAjax(tCaseTodayService.updateTCaseToday(tCaseToday));
    }

    /**
     * 删除今日事件记录
     */
    @PreAuthorize("@ss.hasPermi('eventManage:caseList:list')")
    @Log(title = "今日事件记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tCaseTodayService.deleteTCaseTodayByIds(ids));
    }

    /**
     * 更新信息发布状态
     */
    @Log(title = "今日警情记录", businessType = BusinessType.UPDATE)
    @GetMapping("/finishPublish/{eventId}")
    public AjaxResult finishPublish(@PathVariable Long eventId)
    {
        return toAjax(tCaseTodayService.updateFinishPublish(eventId));
    }
}
