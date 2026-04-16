package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.TScoreRuleMapper;
import com.ruoyi.system.domain.TScoreRule;
import com.ruoyi.system.service.ITScoreRuleService;

@Service
public class TScoreRuleServiceImpl implements ITScoreRuleService
{
    @Autowired
    private TScoreRuleMapper tScoreRuleMapper;

    @Override
    public TScoreRule selectTScoreRuleById(Long id)
    {
        return tScoreRuleMapper.selectTScoreRuleById(id);
    }

    @Override
    public List<TScoreRule> selectTScoreRuleList(TScoreRule tScoreRule)
    {
        return tScoreRuleMapper.selectTScoreRuleList(tScoreRule);
    }

    @Override
    public List<TScoreRule> selectTScoreRuleByConfigCodes(List<String> configCodes)
    {
        return tScoreRuleMapper.selectTScoreRuleByConfigCodes(configCodes);
    }

    @Override
    public int insertTScoreRule(TScoreRule tScoreRule)
    {
        return tScoreRuleMapper.insertTScoreRule(tScoreRule);
    }

    @Override
    public int updateTScoreRule(TScoreRule tScoreRule)
    {
        return tScoreRuleMapper.updateTScoreRule(tScoreRule);
    }

    @Override
    public int deleteTScoreRuleById(Long id)
    {
        return tScoreRuleMapper.deleteTScoreRuleById(id);
    }

    @Override
    public int deleteTScoreRuleByIds(Long[] ids)
    {
        return tScoreRuleMapper.deleteTScoreRuleByIds(ids);
    }
}