package com.ruoyi.system.mapper.overflow;

import java.util.List;
import com.ruoyi.system.domain.overflow.OfWorkflowInstance;

/**
 * 工作流实例Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public interface OfWorkflowInstanceMapper 
{
    /**
     * 查询工作流实例
     * 
     * @param id 工作流实例主键
     * @return 工作流实例
     */
    public OfWorkflowInstance selectOfWorkflowInstanceById(Long id);

    /**
     * 查询工作流实例列表
     * 
     * @param ofWorkflowInstance 工作流实例
     * @return 工作流实例集合
     */
    public List<OfWorkflowInstance> selectOfWorkflowInstanceList(OfWorkflowInstance ofWorkflowInstance);

    /**
     * 新增工作流实例
     * 
     * @param ofWorkflowInstance 工作流实例
     * @return 结果
     */
    public int insertOfWorkflowInstance(OfWorkflowInstance ofWorkflowInstance);

    /**
     * 修改工作流实例
     * 
     * @param ofWorkflowInstance 工作流实例
     * @return 结果
     */
    public int updateOfWorkflowInstance(OfWorkflowInstance ofWorkflowInstance);

    /**
     * 删除工作流实例
     * 
     * @param id 工作流实例主键
     * @return 结果
     */
    public int deleteOfWorkflowInstanceById(Long id);

    /**
     * 批量删除工作流实例
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOfWorkflowInstanceByIds(Long[] ids);
}
