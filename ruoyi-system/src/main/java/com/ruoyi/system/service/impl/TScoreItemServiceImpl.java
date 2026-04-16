package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.TScoreItemMapper;
import com.ruoyi.system.domain.TScoreItem;
import com.ruoyi.system.service.ITScoreItemService;

@Service
public class TScoreItemServiceImpl implements ITScoreItemService
{
    @Autowired
    private TScoreItemMapper tScoreItemMapper;

    @Override
    public TScoreItem selectTScoreItemById(Long id)
    {
        return tScoreItemMapper.selectTScoreItemById(id);
    }

    @Override
    public List<TScoreItem> selectTScoreItemList(TScoreItem tScoreItem)
    {
        return tScoreItemMapper.selectTScoreItemList(tScoreItem);
    }

    @Override
    public int insertTScoreItem(TScoreItem tScoreItem)
    {
        return tScoreItemMapper.insertTScoreItem(tScoreItem);
    }

    @Override
    public int insertTScoreItemBatch(List<TScoreItem> list)
    {
        return tScoreItemMapper.insertTScoreItemBatch(list);
    }

    @Override
    public int updateTScoreItem(TScoreItem tScoreItem)
    {
        return tScoreItemMapper.updateTScoreItem(tScoreItem);
    }

    @Override
    public int deleteTScoreItemById(Long id)
    {
        return tScoreItemMapper.deleteTScoreItemById(id);
    }

    @Override
    public int deleteTScoreItemByIds(Long[] ids)
    {
        return tScoreItemMapper.deleteTScoreItemByIds(ids);
    }
}
