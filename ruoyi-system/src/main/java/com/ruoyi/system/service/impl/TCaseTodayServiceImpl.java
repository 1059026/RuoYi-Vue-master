package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.TCaseTodayMapper;
import com.ruoyi.system.domain.TCaseToday;
import com.ruoyi.system.service.ITCaseTodayService;

/**
 * 今日警情记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
@Service
public class TCaseTodayServiceImpl implements ITCaseTodayService 
{
    @Autowired
    private TCaseTodayMapper tCaseTodayMapper;

    /**
     * 查询今日警情记录
     * 
     * @param id 今日警情记录主键
     * @return 今日警情记录
     */
    @Override
    public TCaseToday selectTCaseTodayById(Long id)
    {
        return tCaseTodayMapper.selectTCaseTodayById(id);
    }

    /**
     * 查询今日警情记录列表
     * 
     * @param tCaseToday 今日警情记录
     * @return 今日警情记录
     */
    @Override
    public List<TCaseToday> selectTCaseTodayList(TCaseToday tCaseToday)
    {
        return tCaseTodayMapper.selectTCaseTodayList(tCaseToday);
    }

    /**
     * 新增今日警情记录
     * 
     * @param tCaseToday 今日警情记录
     * @return 结果
     */
    @Override
    public int insertTCaseToday(TCaseToday tCaseToday)
    {
        return tCaseTodayMapper.insertTCaseToday(tCaseToday);
    }

    /**
     * 修改今日警情记录
     * 
     * @param tCaseToday 今日警情记录
     * @return 结果
     */
    @Override
    public int updateTCaseToday(TCaseToday tCaseToday)
    {
        tCaseToday.setUpdateTime(DateUtils.getNowDate());
        return tCaseTodayMapper.updateTCaseToday(tCaseToday);
    }

    /**
     * 批量删除今日警情记录
     * 
     * @param ids 需要删除的今日警情记录主键
     * @return 结果
     */
    @Override
    public int deleteTCaseTodayByIds(Long[] ids)
    {
        return tCaseTodayMapper.deleteTCaseTodayByIds(ids);
    }

    /**
     * 更新信息发布状态
     *
     * @param eventId 事件ID
     * @return 结果
     */
    @Override
    public int updateFinishPublish(Long eventId)
    {
        TCaseToday caseToday = new TCaseToday();
        caseToday.setId(eventId);
        caseToday.setFinishPublish("1");
        return tCaseTodayMapper.updateTCaseToday(caseToday);
    }

    /**
     * 删除今日警情记录信息
     * 
     * @param id 今日警情记录主键
     * @return 结果
     */
    @Override
    public int deleteTCaseTodayById(Long id)
    {
        return tCaseTodayMapper.deleteTCaseTodayById(id);
    }
}
