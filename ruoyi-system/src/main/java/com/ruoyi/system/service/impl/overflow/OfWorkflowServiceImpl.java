package com.ruoyi.system.service.impl.overflow;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.overflow.OfWorkflowMapper;
import com.ruoyi.system.domain.overflow.OfWorkflow;
import com.ruoyi.system.service.overflow.IOfWorkflowService;

/**
 * 工作流定义Service业务层处理
 * 
 * @author RuoYi-Gen
 * @date 2026-03-10
 */
@Service
public class OfWorkflowServiceImpl implements IOfWorkflowService {
    @Autowired
    private OfWorkflowMapper ofWorkflowMapper;

    /**
     * 查询工作流定义
     * 
     * @param id 工作流定义主键
     * @return 工作流定义
     */
    @Override
    public OfWorkflow selectOfWorkflowById(Long id) {
        return ofWorkflowMapper.selectOfWorkflowById(id);
    }

    /**
     * 查询工作流定义列表
     * 
     * @param ofWorkflow 工作流定义
     * @return 工作流定义
     */
    @Override
    public List<OfWorkflow> selectOfWorkflowList(OfWorkflow ofWorkflow) {
        return ofWorkflowMapper.selectOfWorkflowList(ofWorkflow);
    }

    /**
     * 新增工作流定义
     * 
     * @param ofWorkflow 工作流定义
     * @return 结果
     */
    @Override
    public int insertOfWorkflow(OfWorkflow ofWorkflow) {
        ofWorkflow.setCreateTime(DateUtils.getNowDate());
        return ofWorkflowMapper.insertOfWorkflow(ofWorkflow);
    }

    /**
     * 修改工作流定义
     * 
     * @param ofWorkflow 工作流定义
     * @return 结果
     */
    @Override
    public int updateOfWorkflow(OfWorkflow ofWorkflow) {
        ofWorkflow.setUpdateTime(DateUtils.getNowDate());
        return ofWorkflowMapper.updateOfWorkflow(ofWorkflow);
    }

    /**
     * 批量删除工作流定义
     * 
     * @param ids 需要删除的工作流定义主键
     * @return 结果
     */
    @Override
    public int deleteOfWorkflowByIds(Long[] ids) {
        return ofWorkflowMapper.deleteOfWorkflowByIds(ids);
    }

    /**
     * 删除工作流定义信息
     * 
     * @param id 工作流定义主键
     * @return 结果
     */
    @Override
    public int deleteOfWorkflowById(Long id) {
        return ofWorkflowMapper.deleteOfWorkflowById(id);
    }

    /**
     * 根据类型查询工作流
     * @param type 流程类型
     * @return 工作流定义
     */
    @Override
    public OfWorkflow selectOfWorkflowByType(String type) {
        return ofWorkflowMapper.selectOfWorkflowByType(type);
    }
}
