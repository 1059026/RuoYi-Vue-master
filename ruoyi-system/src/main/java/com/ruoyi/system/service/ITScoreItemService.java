package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.TScoreItem;

public interface ITScoreItemService
{
    public TScoreItem selectTScoreItemById(Long id);

    public List<TScoreItem> selectTScoreItemList(TScoreItem tScoreItem);

    public int insertTScoreItem(TScoreItem tScoreItem);

    public int insertTScoreItemBatch(List<TScoreItem> list);

    public int updateTScoreItem(TScoreItem tScoreItem);

    public int deleteTScoreItemById(Long id);

    public int deleteTScoreItemByIds(Long[] ids);
}
