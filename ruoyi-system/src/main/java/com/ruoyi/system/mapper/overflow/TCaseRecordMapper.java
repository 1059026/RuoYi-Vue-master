package com.ruoyi.system.mapper.overflow;

import java.util.List;
import com.ruoyi.system.domain.overflow.TCaseRecord;

/**
 * 应急事件处理过程记录Mapper接口
 * 
 * @author ruoyi
 */
public interface TCaseRecordMapper 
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
     * 根据事件ID查询时间轴（包含耗时）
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
     * 删除应急事件处理过程记录
     * 
     * @param id 应急事件处理过程记录主键
     * @return 结果
     */
    public int deleteTCaseRecordById(Long id);

    /**
     * 批量删除应急事件处理过程记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTCaseRecordByIds(Long[] ids);
}
