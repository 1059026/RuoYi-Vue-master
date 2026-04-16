package com.ruoyi.system.service.impl.overflow;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.overflow.BaseDeptMapper;
import com.ruoyi.system.domain.overflow.BaseDept;
import com.ruoyi.system.service.overflow.IBaseDeptService;

/**
 * 机构Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
@Service
public class BaseDeptServiceImpl implements IBaseDeptService 
{
    @Autowired
    private BaseDeptMapper baseDeptMapper;

    /**
     * 查询机构
     * 
     * @param id 机构主键
     * @return 机构
     */
    @Override
    public BaseDept selectBaseDeptById(Long id)
    {
        return baseDeptMapper.selectBaseDeptById(id);
    }

    /**
     * 查询机构列表
     * 
     * @param baseDept 机构
     * @return 机构
     */
    @Override
    public List<BaseDept> selectBaseDeptList(BaseDept baseDept)
    {
        return baseDeptMapper.selectBaseDeptList(baseDept);
    }

    /**
     * 新增机构
     * 
     * @param baseDept 机构
     * @return 结果
     */
    @Override
    public int insertBaseDept(BaseDept baseDept)
    {
        return baseDeptMapper.insertBaseDept(baseDept);
    }

    /**
     * 修改机构
     * 
     * @param baseDept 机构
     * @return 结果
     */
    @Override
    public int updateBaseDept(BaseDept baseDept)
    {
        return baseDeptMapper.updateBaseDept(baseDept);
    }

    /**
     * 批量删除机构
     * 
     * @param ids 需要删除的机构主键
     * @return 结果
     */
    @Override
    public int deleteBaseDeptByIds(Long[] ids)
    {
        return baseDeptMapper.deleteBaseDeptByIds(ids);
    }

    /**
     * 删除机构信息
     * 
     * @param id 机构主键
     * @return 结果
     */
    @Override
    public int deleteBaseDeptById(Long id)
    {
        return baseDeptMapper.deleteBaseDeptById(id);
    }
}
