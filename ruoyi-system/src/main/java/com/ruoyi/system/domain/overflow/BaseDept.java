package com.ruoyi.system.domain.overflow;

import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 机构对象 t_base_dept
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public class BaseDept extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 部门编码 */
    private String deptCode;

    /** 部门名称 */
    private String deptName;

    /** 部门类型 */
    private String deptType;

    /** 区划编码 */
    private String areaCode;

    /** 区划名称 */
    private String areName;

    /** 父级ID */
    private Long parentId;

    /** 父级编码 */
    private String parentCode;

    /** 排序值 */
    private Long sort;

    /** 经度（X） */
    private String lng;

    /** 纬度（Y） */
    private String lat;

    /** 禁用标记 */
    private Integer flagDisabled;

    /** 删除标记 */
    private Integer flagDel;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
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
    public void setDeptType(String deptType) 
    {
        this.deptType = deptType;
    }

    public String getDeptType() 
    {
        return deptType;
    }
    public void setAreaCode(String areaCode) 
    {
        this.areaCode = areaCode;
    }

    public String getAreaCode() 
    {
        return areaCode;
    }
    public void setAreName(String areName) 
    {
        this.areName = areName;
    }

    public String getAreName() 
    {
        return areName;
    }
    public void setParentId(Long parentId) 
    {
        this.parentId = parentId;
    }

    public Long getParentId() 
    {
        return parentId;
    }
    public void setParentCode(String parentCode) 
    {
        this.parentCode = parentCode;
    }

    public String getParentCode() 
    {
        return parentCode;
    }
    public void setSort(Long sort) 
    {
        this.sort = sort;
    }

    public Long getSort() 
    {
        return sort;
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
    public void setFlagDisabled(Integer flagDisabled) 
    {
        this.flagDisabled = flagDisabled;
    }

    public Integer getFlagDisabled() 
    {
        return flagDisabled;
    }
    public void setFlagDel(Integer flagDel) 
    {
        this.flagDel = flagDel;
    }

    public Integer getFlagDel() 
    {
        return flagDel;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("deptCode", getDeptCode())
            .append("deptName", getDeptName())
            .append("deptType", getDeptType())
            .append("areaCode", getAreaCode())
            .append("areName", getAreName())
            .append("parentId", getParentId())
            .append("parentCode", getParentCode())
            .append("sort", getSort())
            .append("lng", getLng())
            .append("lat", getLat())
            .append("remark", getRemark())
            .append("flagDisabled", getFlagDisabled())
            .append("flagDel", getFlagDel())
            .toString();
    }
}
