package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.TCaseToday;

/**
 * 今日警情记录Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-12
 */
public interface TCaseTodayMapper 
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
     * 删除今日警情记录
     * 
     * @param id 今日警情记录主键
     * @return 结果
     */
    public int deleteTCaseTodayById(Long id);

    /**
     * 批量删除今日警情记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTCaseTodayByIds(Long[] ids);
}
