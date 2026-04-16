package com.ruoyi.system.service.overflow;

import com.ruoyi.system.domain.dto.AIReportRequest;

public interface IOfAIreportService {
    /**
     * 生成AI报告
     *
     * @param request 事件数据和处置过程
     * @return 生成的报告
     */
    public String generateReport(AIReportRequest request);
}
