package com.ruoyi.web.controller.overflow;

import java.util.List;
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

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.overflow.TCaseRecord;
import com.ruoyi.system.service.overflow.ITCaseRecordService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 应急事件处理过程记录Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/overflow/record")
public class TCaseRecordController extends BaseController
{
    @Autowired
    private ITCaseRecordService tCaseRecordService;

    /**
     * 查询应急事件处理过程记录列表
     */
    @GetMapping("/list")
    public TableDataInfo list(TCaseRecord tCaseRecord)
    {
        startPage();
        List<TCaseRecord> list = tCaseRecordService.selectTCaseRecordList(tCaseRecord);
        return getDataTable(list);
    }

    /**
     * 获取应急事件处理过程记录详细信息
     */
    @Anonymous
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(tCaseRecordService.selectTCaseRecordById(id));
    }

    /**
     * 根据事件ID获取记录集合（包含节点耗时）
     */
    @Anonymous
    @GetMapping(value = "/listByCaseId/{caseId}")
    public AjaxResult getListByCaseId(@PathVariable("caseId") Integer caseId)
    {
        List<TCaseRecord> list = tCaseRecordService.selectTimelineByCaseId(caseId);
        return success(list);
    }

    /**
     * 新增应急事件处理过程记录
     */
    @Log(title = "应急事件处理过程记录", businessType = BusinessType.INSERT)
    @PostMapping
    @Anonymous
    public AjaxResult add(@RequestBody TCaseRecord tCaseRecord)
    {
        return toAjax(tCaseRecordService.insertTCaseRecord(tCaseRecord));
    }

    /**
     * 修改应急事件处理过程记录
     */
    @Log(title = "应急事件处理过程记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TCaseRecord tCaseRecord)
    {
        return toAjax(tCaseRecordService.updateTCaseRecord(tCaseRecord));
    }

    /**
     * 删除应急事件处理过程记录
     */
    @Log(title = "应急事件处理过程记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(tCaseRecordService.deleteTCaseRecordByIds(ids));
    }

    /**
     * 记录任务节点（供前端各环节调用）
     */
    @Log(title = "记录任务节点", businessType = BusinessType.INSERT)
    @PostMapping("/node")
    @Anonymous
    public AjaxResult recordNode(@RequestBody TCaseRecord tCaseRecord)
    {
        if (tCaseRecord.getCaseId() == null) {
            return error("事件ID不能为空");
        }
        if (tCaseRecord.getHandleContent() == null || tCaseRecord.getHandleContent().trim().isEmpty()) {
            return error("操作内容不能为空");
        }
        
        return toAjax(tCaseRecordService.recordCaseNode(
            tCaseRecord.getCaseId(), 
            tCaseRecord.getHandleTime(), 
            tCaseRecord.getHandleContent(),
            tCaseRecord.getOperator()
        ));
    }
}
