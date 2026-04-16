package com.ruoyi.system.domain.overflow;

import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 字典对象 t_base_dict
 * 
 * @author ruoyi
 * @date 2026-03-11
 */
public class BaseDict extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 字典类型 */
    private String dictType;

    /** 字典类型名称 */
    private String typeName;

    /** 字典编码 */
    private String dictCode;

    /** 字典名称 */
    private String dictName;

    /** 排序 */
    private Long sort;

    /** 父级ID */
    private Long parentId;

    /** 父级编码 */
    private String parentCode;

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
    public void setDictType(String dictType) 
    {
        this.dictType = dictType;
    }

    public String getDictType() 
    {
        return dictType;
    }
    public void setTypeName(String typeName) 
    {
        this.typeName = typeName;
    }

    public String getTypeName() 
    {
        return typeName;
    }
    public void setDictCode(String dictCode) 
    {
        this.dictCode = dictCode;
    }

    public String getDictCode() 
    {
        return dictCode;
    }
    public void setDictName(String dictName) 
    {
        this.dictName = dictName;
    }

    public String getDictName() 
    {
        return dictName;
    }
    public void setSort(Long sort) 
    {
        this.sort = sort;
    }

    public Long getSort() 
    {
        return sort;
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
            .append("dictType", getDictType())
            .append("typeName", getTypeName())
            .append("dictCode", getDictCode())
            .append("dictName", getDictName())
            .append("sort", getSort())
            .append("parentId", getParentId())
            .append("parentCode", getParentCode())
            .append("remark", getRemark())
            .append("flagDisabled", getFlagDisabled())
            .append("flagDel", getFlagDel())
            .toString();
    }
}
