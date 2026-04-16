package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.TScoreRule;

public interface ITScoreRuleService
{
    public TScoreRule selectTScoreRuleById(Long id);

    public List<TScoreRule> selectTScoreRuleList(TScoreRule tScoreRule);

    public List<TScoreRule> selectTScoreRuleByConfigCodes(List<String> configCodes);

    public int insertTScoreRule(TScoreRule tScoreRule);

    public int updateTScoreRule(TScoreRule tScoreRule);

    public int deleteTScoreRuleById(Long id);

    public int deleteTScoreRuleByIds(Long[] ids);
}