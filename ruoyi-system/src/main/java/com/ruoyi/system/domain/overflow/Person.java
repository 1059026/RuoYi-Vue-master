package com.ruoyi.system.domain.overflow;

import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 人员对象 t_person
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public class Person extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 人员Id */
    private Long personId;

    /** 人员姓名 */
    private String personName;

    /** 部门编码 */
    private String deptCode;

    /** 所属单位 */
    private String deptName;

    /** 职位 */
    private String position;

    /** 联系电话 */
    private String phone;

    /** 经度 */
    private String lng;

    /** 纬度 */
    private String lat;

    /** 状态 */
    private String status;

    /** 是否专家 */
    private Integer isExpert;

    /** 分组编码 */
    private Integer groupCode;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPersonId(Long personId) 
    {
        this.personId = personId;
    }

    public Long getPersonId() 
    {
        return personId;
    }
    public void setPersonName(String personName) 
    {
        this.personName = personName;
    }

    public String getPersonName() 
    {
        return personName;
    }
    public void setDeptCode(String deptCode) 
    {
        this.deptCode = deptCode;
    }

    public String getDeptCode() 
    {
        return deptCode;
    }
    public void setDeptName(String deptName) 
    {
        this.deptName = deptName;
    }

    public String getDeptName() 
    {
        return deptName;
    }
    public void setPosition(String position) 
    {
        this.position = position;
    }

    public String getPosition() 
    {
        return position;
    }
    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }
    public void setLng(String lng) 
    {
        this.lng = lng;
    }

    public String getLng() 
    {
        return lng;
    }
    public void setLat(String lat) 
    {
        this.lat = lat;
    }

    public String getLat() 
    {
        return lat;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setIsExpert(Integer isExpert) 
    {
        this.isExpert = isExpert;
    }

    public Integer getIsExpert() 
    {
        return isExpert;
    }
    public void setGroupCode(Integer groupCode) 
    {
        this.groupCode = groupCode;
    }

    public Integer getGroupCode() 
    {
        return groupCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("personId", getPersonId())
            .append("personName", getPersonName())
            .append("deptCode", getDeptCode())
            .append("deptName", getDeptName())
            .append("position", getPosition())
            .append("phone", getPhone())
            .append("lng", getLng())
            .append("lat", getLat())
            .append("status", getStatus())
            .append("isExpert", getIsExpert())
            .append("groupCode", getGroupCode())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
