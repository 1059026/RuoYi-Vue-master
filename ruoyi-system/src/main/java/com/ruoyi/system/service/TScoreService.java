package com.ruoyi.system.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.system.domain.TScoreItem;
import com.ruoyi.system.domain.TScoreMain;
import com.ruoyi.system.domain.TScoreRule;
import com.ruoyi.system.service.ITScoreItemService;
import com.ruoyi.system.service.ITScoreMainService;
import com.ruoyi.system.service.ITScoreRuleService;

@Service
public class TScoreService
{
    @Autowired
    private ITScoreMainService tScoreMainService;

    @Autowired
    private ITScoreItemService tScoreItemService;

    @Autowired
    private ITScoreRuleService tScoreRuleService;

    public List<TScoreRule> getScoreRulesByEventCaseType(String caseType)
    {
        List<String> configCodes = new ArrayList<>();
        configCodes.add("000");
        if (caseType != null && !caseType.isEmpty())
        {
            configCodes.add(caseType);
        }
        return tScoreRuleService.selectTScoreRuleByConfigCodes(configCodes);
    }

    public TScoreMain getScoreMainByEventId(String eventId)
    {
        TScoreMain main = tScoreMainService.selectTScoreMainByEventId(eventId);
        if (main != null)
        {
            TScoreItem queryItem = new TScoreItem();
            queryItem.setScoreId(main.getId());
            List<TScoreItem> items = tScoreItemService.selectTScoreItemList(queryItem);
            main.setItems(items);
        }
        return main;
    }

    @Transactional
    public boolean saveScore(String eventId, String caseType, String configCode, BigDecimal totalScore,
                            String scoreUser, String scoreRemark, List<TScoreItem> items)
    {
        TScoreMain main = new TScoreMain();
        main.setEventId(eventId);
        main.setConfigCode(configCode);
        main.setTotalScore(totalScore);
        main.setScoreUser(scoreUser);
        main.setScoreRemark(scoreRemark);
        int result = tScoreMainService.insertTScoreMain(main);
        if (result > 0 && main.getId() != null)
        {
            for (TScoreItem item : items)
            {
                item.setScoreId(main.getId());
                item.setEventId(eventId);
            }
            tScoreItemService.insertTScoreItemBatch(items);
            return true;
        }
        return false;
    }

    public boolean updateScore(String eventId, String caseType, String configCode, BigDecimal totalScore,
                              String scoreUser, String scoreRemark, List<TScoreItem> items)
    {
        TScoreMain existingMain = tScoreMainService.selectTScoreMainByEventId(eventId);
        if (existingMain != null)
        {
            tScoreItemService.deleteTScoreItemByIds(new Long[]{existingMain.getId()});
            tScoreMainService.deleteTScoreMainById(existingMain.getId());
        }
        return saveScore(eventId, caseType, configCode, totalScore, scoreUser, scoreRemark, items);
    }
}
