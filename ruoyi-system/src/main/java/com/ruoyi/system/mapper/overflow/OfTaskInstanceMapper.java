package com.ruoyi.system.mapper.overflow;

import java.util.List;
import com.ruoyi.system.domain.overflow.OfTaskInstance;

/**
 * 任务实例Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public interface OfTaskInstanceMapper 
{
    /**
     * 查询任务实例
     * 
     * @param id 任务实例主键
     * @return 任务实例
     */
    public OfTaskInstance selectOfTaskInstanceById(Long id);

    /**
     * 查询任务实例列表
     * 
     * @param ofTaskInstance 任务实例
     * @return 任务实例集合
     */
    public List<OfTaskInstance> selectOfTaskInstanceList(OfTaskInstance ofTaskInstance);

    /**
     * 新增任务实例
     * 
     * @param ofTaskInstance 任务实例
     * @return 结果
     */
    public int insertOfTaskInstance(OfTaskInstance ofTaskInstance);

    /**
     * 修改任务实例
     * 
     * @param ofTaskInstance 任务实例
     * @return 结果
     */
    public int updateOfTaskInstance(OfTaskInstance ofTaskInstance);

    /**
     * 删除任务实例
     * 
     * @param id 任务实例主键
     * @return 结果
     */
    public int deleteOfTaskInstanceById(Long id);

    /**
     * 批量删除任务实例
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOfTaskInstanceByIds(Long[] ids);

    /**
     * 查询当前用户的待办任务列表，包含关联的事件信息
     *
     * @param assignee 当前用户ID
     * @return 待办任务列表（包含扩展的事件信息）
     */
    public List<java.util.Map<String, Object>> selectMyPendingTasks(Long assignee);

    /**
     * 按节点类型统计平均任务耗时（毫秒）
     *
     * @param nodeType 节点类型
     * @return 平均耗时（毫秒）
     */
    public Long selectAverageDurationMillisByNodeType(String nodeType);
}
