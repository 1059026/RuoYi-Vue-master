package com.ruoyi.system.service.overflow;

import java.util.List;
import com.ruoyi.system.domain.overflow.BaseDict;

/**
 * 字典Service接口
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public interface IBaseDictService 
{
    /**
     * 查询字典
     * 
     * @param id 字典主键
     * @return 字典
     */
    public BaseDict selectBaseDictById(Long id);

    /**
     * 查询字典列表
     * 
     * @param baseDict 字典
     * @return 字典集合
     */
    public List<BaseDict> selectBaseDictList(BaseDict baseDict);

    /**
     * 新增字典
     * 
     * @param baseDict 字典
     * @return 结果
     */
    public int insertBaseDict(BaseDict baseDict);

    /**
     * 修改字典
     * 
     * @param baseDict 字典
     * @return 结果
     */
    public int updateBaseDict(BaseDict baseDict);

    /**
     * 批量删除字典
     * 
     * @param ids 需要删除的字典主键集合
     * @return 结果
     */
    public int deleteBaseDictByIds(Long[] ids);

    /**
     * 删除字典信息
     * 
     * @param id 字典主键
     * @return 结果
     */
    public int deleteBaseDictById(Long id);
}
