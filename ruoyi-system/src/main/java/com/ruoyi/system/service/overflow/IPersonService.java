package com.ruoyi.system.service.overflow;

import java.util.List;
import com.ruoyi.system.domain.overflow.Person;

/**
 * 人员Service接口
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public interface IPersonService 
{
    /**
     * 查询人员
     * 
     * @param id 人员主键
     * @return 人员
     */
    public Person selectPersonById(Long id);

    /**
     * 查询人员列表
     * 
     * @param person 人员
     * @return 人员集合
     */
    public List<Person> selectPersonList(Person person);

    /**
     * 新增人员
     * 
     * @param person 人员
     * @return 结果
     */
    public int insertPerson(Person person);

    /**
     * 修改人员
     * 
     * @param person 人员
     * @return 结果
     */
    public int updatePerson(Person person);

    /**
     * 批量删除人员
     * 
     * @param ids 需要删除的人员主键集合
     * @return 结果
     */
    public int deletePersonByIds(Long[] ids);

    /**
     * 删除人员信息
     * 
     * @param id 人员主键
     * @return 结果
     */
    public int deletePersonById(Long id);
}
