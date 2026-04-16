package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.TScoreMainMapper;
import com.ruoyi.system.domain.TScoreMain;
import com.ruoyi.system.service.ITScoreMainService;

@Service
public class TScoreMainServiceImpl implements ITScoreMainService
{
    @Autowired
    private TScoreMainMapper tScoreMainMapper;

    @Override
    public TScoreMain selectTScoreMainById(Long id)
    {
        return tScoreMainMapper.selectTScoreMainById(id);
    }

    @Override
    public TScoreMain selectTScoreMainByEventId(String eventId)
    {
        return tScoreMainMapper.selectTScoreMainByEventId(eventId);
    }

    @Override
    public List<TScoreMain> selectTScoreMainList(TScoreMain tScoreMain)
    {
        return tScoreMainMapper.selectTScoreMainList(tScoreMain);
    }

    @Override
    public int insertTScoreMain(TScoreMain tScoreMain)
    {
        return tScoreMainMapper.insertTScoreMain(tScoreMain);
    }

    @Override
    public int updateTScoreMain(TScoreMain tScoreMain)
    {
        return tScoreMainMapper.updateTScoreMain(tScoreMain);
    }

    @Override
    public int deleteTScoreMainById(Long id)
    {
        return tScoreMainMapper.deleteTScoreMainById(id);
    }

    @Override
    public int deleteTScoreMainByIds(Long[] ids)
    {
        return tScoreMainMapper.deleteTScoreMainByIds(ids);
    }
}
