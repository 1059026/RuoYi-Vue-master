package com.ruoyi.system.service.overflow;

import java.util.List;
import com.ruoyi.system.domain.overflow.OfWorkflow;

/**
 * 工作流定义Service接口
 * 
 * @author RuoYi-Gen
 * @date 2026-03-10
 */
public interface IOfWorkflowService {
    /**
     * 查询工作流定义
     * 
     * @param id 工作流定义主键
     * @return 工作流定义
     */
    public OfWorkflow selectOfWorkflowById(Long id);

    /**
     * 查询工作流定义列表
     * 
     * @param ofWorkflow 工作流定义
     * @return 工作流定义集合
     */
    public List<OfWorkflow> selectOfWorkflowList(OfWorkflow ofWorkflow);

    /**
     * 新增工作流定义
     * 
     * @param ofWorkflow 工作流定义
     * @return 结果
     */
    public int insertOfWorkflow(OfWorkflow ofWorkflow);

    /**
     * 修改工作流定义
     * 
     * @param ofWorkflow 工作流定义
     * @return 结果
     */
    public int updateOfWorkflow(OfWorkflow ofWorkflow);

    /**
     * 批量删除工作流定义
     * 
     * @param ids 需要删除的工作流定义主键集合
     * @return 结果
     */
    public int deleteOfWorkflowByIds(Long[] ids);

    /**
     * 删除工作流定义信息
     * 
     * @param id 工作流定义主键
     * @return 结果
     */
    public int deleteOfWorkflowById(Long id);

    /**
     * 根据类型查询工作流
     * @param type 流程类型
     * @return 工作流定义
     */
    public OfWorkflow selectOfWorkflowByType(String type);
}
