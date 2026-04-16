package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

public class TScoreMain extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private String eventId;

    private String configCode;

    private BigDecimal totalScore;

    private String scoreUser;

    private String scoreRemark;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    private List<TScoreItem> items;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setEventId(String eventId)
    {
        this.eventId = eventId;
    }

    public String getEventId()
    {
        return eventId;
    }

    public void setConfigCode(String configCode)
    {
        this.configCode = configCode;
    }

    public String getConfigCode()
    {
        return configCode;
    }

    public void setTotalScore(BigDecimal totalScore)
    {
        this.totalScore = totalScore;
    }

    public BigDecimal getTotalScore()
    {
        return totalScore;
    }

    public void setScoreUser(String scoreUser)
    {
        this.scoreUser = scoreUser;
    }

    public String getScoreUser()
    {
        return scoreUser;
    }

    public void setScoreRemark(String scoreRemark)
    {
        this.scoreRemark = scoreRemark;
    }

    public String getScoreRemark()
    {
        return scoreRemark;
    }

    public void setCreateTime(Date createTime)
    {
        this.createTime = createTime;
    }

    public Date getCreateTime()
    {
        return createTime;
    }

    public List<TScoreItem> getItems()
    {
        return items;
    }

    public void setItems(List<TScoreItem> items)
    {
        this.items = items;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("eventId", getEventId())
            .append("configCode", getConfigCode())
            .append("totalScore", getTotalScore())
            .append("scoreUser", getScoreUser())
            .append("scoreRemark", getScoreRemark())
            .append("createTime", getCreateTime())
            .toString();
    }
}
