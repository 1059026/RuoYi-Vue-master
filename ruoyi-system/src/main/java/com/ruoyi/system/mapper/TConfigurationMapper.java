package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.TConfiguration;

public interface TConfigurationMapper
{
    public TConfiguration selectTConfigurationById(Long id);

    public List<TConfiguration> selectTConfigurationList(TConfiguration tConfiguration);

    public int insertTConfiguration(TConfiguration tConfiguration);

    public int updateTConfiguration(TConfiguration tConfiguration);

    public int deleteTConfigurationById(Long id);

    public int deleteTConfigurationByIds(Long[] ids);
}