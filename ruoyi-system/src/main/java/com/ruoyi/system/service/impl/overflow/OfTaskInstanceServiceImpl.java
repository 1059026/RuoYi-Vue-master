package com.ruoyi.system.service.impl.overflow;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.overflow.OfTaskInstanceMapper;
import com.ruoyi.system.domain.overflow.OfTaskInstance;
import com.ruoyi.system.service.overflow.IOfTaskInstanceService;

/**
 * 任务实例Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
@Service
public class OfTaskInstanceServiceImpl implements IOfTaskInstanceService 
{
    @Autowired
    private OfTaskInstanceMapper ofTaskInstanceMapper;

    /**
     * 查询任务实例
     * 
     * @param id 任务实例主键
     * @return 任务实例
     */
    @Override
    public OfTaskInstance selectOfTaskInstanceById(Long id)
    {
        return ofTaskInstanceMapper.selectOfTaskInstanceById(id);
    }

    /**
     * 查询任务实例列表
     * 
     * @param ofTaskInstance 任务实例
     * @return 任务实例
     */
    @Override
    public List<OfTaskInstance> selectOfTaskInstanceList(OfTaskInstance ofTaskInstance)
    {
        return ofTaskInstanceMapper.selectOfTaskInstanceList(ofTaskInstance);
    }

    /**
     * 新增任务实例
     * 
     * @param ofTaskInstance 任务实例
     * @return 结果
     */
    @Override
    public int insertOfTaskInstance(OfTaskInstance ofTaskInstance)
    {
        return ofTaskInstanceMapper.insertOfTaskInstance(ofTaskInstance);
    }

    /**
     * 修改任务实例
     * 
     * @param ofTaskInstance 任务实例
     * @return 结果
     */
    @Override
    public int updateOfTaskInstance(OfTaskInstance ofTaskInstance)
    {
        return ofTaskInstanceMapper.updateOfTaskInstance(ofTaskInstance);
    }

    /**
     * 批量删除任务实例
     * 
     * @param ids 需要删除的任务实例主键
     * @return 结果
     */
    @Override
    public int deleteOfTaskInstanceByIds(Long[] ids)
    {
        return ofTaskInstanceMapper.deleteOfTaskInstanceByIds(ids);
    }

    /**
     * 删除任务实例信息
     * 
     * @param id 任务实例主键
     * @return 结果
     */
    @Override
    public int deleteOfTaskInstanceById(Long id)
    {
        return ofTaskInstanceMapper.deleteOfTaskInstanceById(id);
    }

    /**
     * 查询我的待办任务
     */
    @Override
    public List<java.util.Map<String, Object>> selectMyPendingTasks(Long userId) {
        return ofTaskInstanceMapper.selectMyPendingTasks(userId);
    }

    /**
     * 按节点类型查询平均耗时（毫秒）
     */
    @Override
    public Long selectAverageDurationMillisByNodeType(String nodeType)
    {
        return ofTaskInstanceMapper.selectAverageDurationMillisByNodeType(nodeType);
    }
}
