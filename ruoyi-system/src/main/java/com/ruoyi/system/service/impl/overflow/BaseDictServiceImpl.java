package com.ruoyi.system.service.impl.overflow;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.overflow.BaseDictMapper;
import com.ruoyi.system.domain.overflow.BaseDict;
import com.ruoyi.system.service.overflow.IBaseDictService;

/**
 * 字典Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
@Service
public class BaseDictServiceImpl implements IBaseDictService 
{
    @Autowired
    private BaseDictMapper baseDictMapper;

    /**
     * 查询字典
     * 
     * @param id 字典主键
     * @return 字典
     */
    @Override
    public BaseDict selectBaseDictById(Long id)
    {
        return baseDictMapper.selectBaseDictById(id);
    }

    /**
     * 查询字典列表
     * 
     * @param baseDict 字典
     * @return 字典
     */
    @Override
    public List<BaseDict> selectBaseDictList(BaseDict baseDict)
    {
        return baseDictMapper.selectBaseDictList(baseDict);
    }

    /**
     * 新增字典
     * 
     * @param baseDict 字典
     * @return 结果
     */
    @Override
    public int insertBaseDict(BaseDict baseDict)
    {
        return baseDictMapper.insertBaseDict(baseDict);
    }

    /**
     * 修改字典
     * 
     * @param baseDict 字典
     * @return 结果
     */
    @Override
    public int updateBaseDict(BaseDict baseDict)
    {
        return baseDictMapper.updateBaseDict(baseDict);
    }

    /**
     * 批量删除字典
     * 
     * @param ids 需要删除的字典主键
     * @return 结果
     */
    @Override
    public int deleteBaseDictByIds(Long[] ids)
    {
        return baseDictMapper.deleteBaseDictByIds(ids);
    }

    /**
     * 删除字典信息
     * 
     * @param id 字典主键
     * @return 结果
     */
    @Override
    public int deleteBaseDictById(Long id)
    {
        return baseDictMapper.deleteBaseDictById(id);
    }
}
