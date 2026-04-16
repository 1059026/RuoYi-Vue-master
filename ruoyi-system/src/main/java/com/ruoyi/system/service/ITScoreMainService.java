package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.TScoreMain;

public interface ITScoreMainService
{
    public TScoreMain selectTScoreMainById(Long id);

    public TScoreMain selectTScoreMainByEventId(String eventId);

    public List<TScoreMain> selectTScoreMainList(TScoreMain tScoreMain);

    public int insertTScoreMain(TScoreMain tScoreMain);

    public int updateTScoreMain(TScoreMain tScoreMain);

    public int deleteTScoreMainById(Long id);

    public int deleteTScoreMainByIds(Long[] ids);
}
