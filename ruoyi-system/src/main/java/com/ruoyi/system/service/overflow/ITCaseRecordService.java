package com.ruoyi.system.service.overflow;

import java.util.List;
import com.ruoyi.system.domain.overflow.TCaseRecord;

/**
 * 应急事件处理过程记录Service接口
 * 
 * @author ruoyi
 */
public interface ITCaseRecordService 
{
    /**
     * 查询应急事件处理过程记录
     * 
     * @param id 应急事件处理过程记录主键
     * @return 应急事件处理过程记录
     */
    public TCaseRecord selectTCaseRecordById(Long id);

    /**
     * 查询应急事件处理过程记录列表
     * 
     * @param tCaseRecord 应急事件处理过程记录
     * @return 应急事件处理过程记录集合
     */
    public List<TCaseRecord> selectTCaseRecordList(TCaseRecord tCaseRecord);

    /**
     * 根据事件ID查询时间轴（包含耗时格式化）
     * 
     * @param caseId 事件ID
     * @return 时间轴记录集合
     */
    public List<TCaseRecord> selectTimelineByCaseId(Integer caseId);

    /**
     * 新增应急事件处理过程记录
     * 
     * @param tCaseRecord 应急事件处理过程记录
     * @return 结果
     */
    public int insertTCaseRecord(TCaseRecord tCaseRecord);

    /**
     * 修改应急事件处理过程记录
     * 
     * @param tCaseRecord 应急事件处理过程记录
     * @return 结果
     */
    public int updateTCaseRecord(TCaseRecord tCaseRecord);

    /**
     * 批量删除应急事件处理过程记录
     * 
     * @param ids 需要删除的应急事件处理过程记录主键集合
     * @return 结果
     */
    public int deleteTCaseRecordByIds(Long[] ids);

    /**
     * 删除应急事件处理过程记录信息
     * 
     * @param id 应急事件处理过程记录主键
     * @return 结果
     */
    public int deleteTCaseRecordById(Long id);
    
    /**
     * 记录任务节点接口
     * 
     * @param caseId 事件id
     * @param handleTime 操作时间 (字符串或日期)
     * @param handleContent 操作内容
     * @param operator 操作人（可选）
     * @return 结果
     */
    public int recordCaseNode(Integer caseId, java.util.Date handleTime, String handleContent, String operator);
}
