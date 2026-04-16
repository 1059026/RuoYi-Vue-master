package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.TConfigurationMapper;
import com.ruoyi.system.domain.TConfiguration;
import com.ruoyi.system.service.ITConfigurationService;

@Service
public class TConfigurationServiceImpl implements ITConfigurationService
{
    @Autowired
    private TConfigurationMapper tConfigurationMapper;

    @Override
    public TConfiguration selectTConfigurationById(Long id)
    {
        return tConfigurationMapper.selectTConfigurationById(id);
    }

    @Override
    public List<TConfiguration> selectTConfigurationList(TConfiguration tConfiguration)
    {
        return tConfigurationMapper.selectTConfigurationList(tConfiguration);
    }

    @Override
    public int insertTConfiguration(TConfiguration tConfiguration)
    {
        return tConfigurationMapper.insertTConfiguration(tConfiguration);
    }

    @Override
    public int updateTConfiguration(TConfiguration tConfiguration)
    {
        return tConfigurationMapper.updateTConfiguration(tConfiguration);
    }

    @Override
    public int deleteTConfigurationById(Long id)
    {
        return tConfigurationMapper.deleteTConfigurationById(id);
    }

    @Override
    public int deleteTConfigurationByIds(Long[] ids)
    {
        return tConfigurationMapper.deleteTConfigurationByIds(ids);
    }
}