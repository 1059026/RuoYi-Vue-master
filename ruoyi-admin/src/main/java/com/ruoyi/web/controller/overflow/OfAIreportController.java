package com.ruoyi.web.controller.overflow;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.TCaseToday;
import com.ruoyi.system.domain.dto.AIReportRequest;
import com.ruoyi.system.service.overflow.IOfAIreportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/overflow/aireport")
public class OfAIreportController extends BaseController {

    @Autowired
    private IOfAIreportService aiReportService;

    @PostMapping("/generate")
    public AjaxResult generate(@RequestBody AIReportRequest request) {
        String report = aiReportService.generateReport(request);
        return AjaxResult.success("report", report);
    }
}
