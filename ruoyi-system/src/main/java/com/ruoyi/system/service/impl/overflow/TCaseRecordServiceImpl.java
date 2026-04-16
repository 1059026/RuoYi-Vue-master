package com.ruoyi.system.service.impl.overflow;

import java.util.List;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.overflow.TCaseRecordMapper;
import com.ruoyi.system.domain.overflow.TCaseRecord;
import com.ruoyi.system.service.overflow.ITCaseRecordService;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;

import com.ruoyi.common.utils.StringUtils;

/**
 * 应急事件处理过程记录Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class TCaseRecordServiceImpl implements ITCaseRecordService 
{
    @Autowired
    private TCaseRecordMapper tCaseRecordMapper;

    /**
     * 查询应急事件处理过程记录
     * 
     * @param id 应急事件处理过程记录主键
     * @return 应急事件处理过程记录
     */
    @Override
    public TCaseRecord selectTCaseRecordById(Long id)
    {
        return tCaseRecordMapper.selectTCaseRecordById(id);
    }

    /**
     * 查询应急事件处理过程记录列表
     * 
     * @param tCaseRecord 应急事件处理过程记录
     * @return 应急事件处理过程记录
     */
    @Override
    public List<TCaseRecord> selectTCaseRecordList(TCaseRecord tCaseRecord)
    {
        return tCaseRecordMapper.selectTCaseRecordList(tCaseRecord);
    }

    /**
     * 根据事件ID查询时间轴（包含耗时格式化）
     * 
     * @param caseId 事件ID
     * @return 时间轴记录集合
     */
    @Override
    public List<TCaseRecord> selectTimelineByCaseId(Integer caseId)
    {
        List<TCaseRecord> list = tCaseRecordMapper.selectTimelineByCaseId(caseId);
        for (TCaseRecord record : list) {
            if (record.getDurationSeconds() != null) {
                long seconds = record.getDurationSeconds();
                if (seconds < 0) {
                    record.setDurationDesc("0秒");
                } else if (seconds < 60) {
                    record.setDurationDesc(seconds + "秒");
                } else if (seconds < 3600) {
                    long minutes = seconds / 60;
                    long remainSeconds = seconds % 60;
                    record.setDurationDesc(minutes + "分" + (remainSeconds > 0 ? remainSeconds + "秒" : ""));
                } else {
                    long hours = seconds / 3600;
                    long remainMinutes = (seconds % 3600) / 60;
                    record.setDurationDesc(hours + "小时" + (remainMinutes > 0 ? remainMinutes + "分" : ""));
                }
            } else {
                record.setDurationDesc("-"); // 第一条记录没有上一条
            }
        }
        return list;
    }

    /**
     * 新增应急事件处理过程记录
     * 
     * @param tCaseRecord 应急事件处理过程记录
     * @return 结果
     */
    @Override
    public int insertTCaseRecord(TCaseRecord tCaseRecord)
    {
        tCaseRecord.setCreateTime(DateUtils.getNowDate());
        return tCaseRecordMapper.insertTCaseRecord(tCaseRecord);
    }

    /**
     * 修改应急事件处理过程记录
     * 
     * @param tCaseRecord 应急事件处理过程记录
     * @return 结果
     */
    @Override
    public int updateTCaseRecord(TCaseRecord tCaseRecord)
    {
        return tCaseRecordMapper.updateTCaseRecord(tCaseRecord);
    }

    /**
     * 批量删除应急事件处理过程记录
     * 
     * @param ids 需要删除的应急事件处理过程记录主键
     * @return 结果
     */
    @Override
    public int deleteTCaseRecordByIds(Long[] ids)
    {
        return tCaseRecordMapper.deleteTCaseRecordByIds(ids);
    }

    /**
     * 删除应急事件处理过程记录信息
     * 
     * @param id 应急事件处理过程记录主键
     * @return 结果
     */
    @Override
    public int deleteTCaseRecordById(Long id)
    {
        return tCaseRecordMapper.deleteTCaseRecordById(id);
    }

    /**
     * 记录任务节点接口
     * 
     * @param caseId 事件id
     * @param handleTime 操作时间
     * @param handleContent 操作内容
     * @param operator 操作人（可选）
     * @return 结果
     */
    @Override
    public int recordCaseNode(Integer caseId, Date handleTime, String handleContent, String operator) 
    {
        TCaseRecord record = new TCaseRecord();
        record.setCaseId(caseId);
        record.setHandleTime(handleTime != null ? handleTime : DateUtils.getNowDate());
        record.setHandleContent(handleContent);
        record.setCreateTime(DateUtils.getNowDate());
        
        // 优先使用传入的操作人信息
        if (StringUtils.isNotEmpty(operator)) {
            record.setOperator(operator);
        } else {
            try {
                // 尝试获取当前操作人员（后端调用场景）
                String username = SecurityUtils.getUsername();
                record.setOperator(username);
            } catch (Exception e) {
                // 大屏等未登录调用场景，无法获取到用户，允许操作人为空，正常执行插入
            }
        }
        
        return tCaseRecordMapper.insertTCaseRecord(record);
    }
}
