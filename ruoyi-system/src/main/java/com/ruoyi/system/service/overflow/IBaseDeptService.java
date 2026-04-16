package com.ruoyi.system.service.overflow;

import java.util.List;
import com.ruoyi.system.domain.overflow.BaseDept;

/**
 * 机构Service接口
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public interface IBaseDeptService 
{
    /**
     * 查询机构
     * 
     * @param id 机构主键
     * @return 机构
     */
    public BaseDept selectBaseDeptById(Long id);

    /**
     * 查询机构列表
     * 
     * @param baseDept 机构
     * @return 机构集合
     */
    public List<BaseDept> selectBaseDeptList(BaseDept baseDept);

    /**
     * 新增机构
     * 
     * @param baseDept 机构
     * @return 结果
     */
    public int insertBaseDept(BaseDept baseDept);

    /**
     * 修改机构
     * 
     * @param baseDept 机构
     * @return 结果
     */
    public int updateBaseDept(BaseDept baseDept);

    /**
     * 批量删除机构
     * 
     * @param ids 需要删除的机构主键集合
     * @return 结果
     */
    public int deleteBaseDeptByIds(Long[] ids);

    /**
     * 删除机构信息
     * 
     * @param id 机构主键
     * @return 结果
     */
    public int deleteBaseDeptById(Long id);
}
