package com.ruoyi.web.controller.system;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.TScoreItem;
import com.ruoyi.system.domain.TScoreMain;
import com.ruoyi.system.domain.TScoreRule;
import com.ruoyi.system.service.TScoreService;

@RestController
@RequestMapping("/system/score")
public class TScoreController extends BaseController
{
    @Autowired
    private TScoreService tScoreService;

    @PreAuthorize("@ss.hasPermi('eventManage:endList:query')")
    @GetMapping("/rules/{caseType}")
    public AjaxResult getScoreRules(@PathVariable("caseType") String caseType)
    {
        List<TScoreRule> rules = tScoreService.getScoreRulesByEventCaseType(caseType);
        return success(rules);
    }

    @PreAuthorize("@ss.hasPermi('eventManage:endList:query')")
    @GetMapping("/main/{eventId}")
    public AjaxResult getScoreMain(@PathVariable("eventId") String eventId)
    {
        TScoreMain main = tScoreService.getScoreMainByEventId(eventId);
        return success(main);
    }

    @PreAuthorize("@ss.hasPermi('eventManage:endList:edit')")
    @Log(title = "事件评分", businessType = BusinessType.INSERT)
    @PostMapping("/save")
    public AjaxResult saveScore(@RequestBody ScoreSaveRequest request)
    {
        List<TScoreItem> items = new ArrayList<>();
        if (request.getScores() != null)
        {
            for (ScoreItemRequest itemReq : request.getScores())
            {
                TScoreItem item = new TScoreItem();
                item.setRuleId(itemReq.getRuleId());
                item.setScore(itemReq.getScore());
                items.add(item);
            }
        }
        boolean result = tScoreService.saveScore(
            request.getEventId(),
            request.getCaseType(),
            request.getConfigCode(),
            request.getTotalScore(),
            request.getScoreUser(),
            request.getScoreRemark(),
            items
        );
        return result ? success() : error("评分保存失败");
    }

    public static class ScoreSaveRequest
    {
        private String eventId;
        private String caseType;
        private String configCode;
        private BigDecimal totalScore;
        private String scoreUser;
        private String scoreRemark;
        private List<ScoreItemRequest> scores;

        public String getEventId() { return eventId; }
        public void setEventId(String eventId) { this.eventId = eventId; }
        public String getCaseType() { return caseType; }
        public void setCaseType(String caseType) { this.caseType = caseType; }
        public String getConfigCode() { return configCode; }
        public void setConfigCode(String configCode) { this.configCode = configCode; }
        public BigDecimal getTotalScore() { return totalScore; }
        public void setTotalScore(BigDecimal totalScore) { this.totalScore = totalScore; }
        public String getScoreUser() { return scoreUser; }
        public void setScoreUser(String scoreUser) { this.scoreUser = scoreUser; }
        public String getScoreRemark() { return scoreRemark; }
        public void setScoreRemark(String scoreRemark) { this.scoreRemark = scoreRemark; }
        public List<ScoreItemRequest> getScores() { return scores; }
        public void setScores(List<ScoreItemRequest> scores) { this.scores = scores; }
    }

    public static class ScoreItemRequest
    {
        private Long ruleId;
        private Integer score;

        public Long getRuleId() { return ruleId; }
        public void setRuleId(Long ruleId) { this.ruleId = ruleId; }
        public Integer getScore() { return score; }
        public void setScore(Integer score) { this.score = score; }
    }
}
