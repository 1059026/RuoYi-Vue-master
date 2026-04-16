package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.TCaseToday;

/**
 * 今日警情记录Service接口
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
public interface ITCaseTodayService 
{
    /**
     * 查询今日警情记录
     * 
     * @param id 今日警情记录主键
     * @return 今日警情记录
     */
    public TCaseToday selectTCaseTodayById(Long id);

    /**
     * 查询今日警情记录列表
     * 
     * @param tCaseToday 今日警情记录
     * @return 今日警情记录集合
     */
    public List<TCaseToday> selectTCaseTodayList(TCaseToday tCaseToday);

    /**
     * 新增今日警情记录
     * 
     * @param tCaseToday 今日警情记录
     * @return 结果
     */
    public int insertTCaseToday(TCaseToday tCaseToday);

    /**
     * 修改今日警情记录
     * 
     * @param tCaseToday 今日警情记录
     * @return 结果
     */
    public int updateTCaseToday(TCaseToday tCaseToday);

    /**
     * 批量删除今日警情记录
     * 
     * @param ids 需要删除的今日警情记录主键集合
     * @return 结果
     */
    public int deleteTCaseTodayByIds(Long[] ids);

    /**
     * 更新信息发布状态
     *
     * @param eventId 事件ID
     * @return 结果
     */
    public int updateFinishPublish(Long eventId);

    /**
     * 删除今日警情记录信息
     * 
     * @param id 今日警情记录主键
     * @return 结果
     */
    public int deleteTCaseTodayById(Long id);
}
