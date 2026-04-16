package com.ruoyi.system.service.impl.overflow;

import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationParam;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.common.Message;
import com.alibaba.dashscope.common.Role;
import com.alibaba.dashscope.exception.ApiException;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import com.ruoyi.system.domain.TCaseToday;
import com.ruoyi.system.domain.dto.AIReportRequest;
import com.ruoyi.system.domain.overflow.TCaseRecord;
import com.ruoyi.system.service.overflow.IOfAIreportService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;

@Service
public class OfAIreportServiceImpl implements IOfAIreportService {

    @Value("${dashscope.api-key}")
    private String dashscopeApiKey;

    @Override
    public String generateReport(AIReportRequest request) {
        if (request == null || request.getEventData() == null) {
            return "Error: 请求数据或事件数据不能为空。";
        }
        String prompt = buildPrompt(request.getEventData(), request.getDisposalProcess());
        Generation gen = new Generation();

        Message userMsg = Message.builder()
                .role(Role.USER.getValue())
                .content(prompt)
                .build();

        GenerationParam param = GenerationParam.builder()
                .apiKey(dashscopeApiKey)
                .model("qwen-plus")
                .messages(Arrays.asList(userMsg))
                .resultFormat(GenerationParam.ResultFormat.MESSAGE)
                .build();
        try {
            GenerationResult result = gen.call(param);
            return result.getOutput().getChoices().get(0).getMessage().getContent();
        } catch (ApiException | NoApiKeyException | InputRequiredException e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    private String buildPrompt(TCaseToday eventData, List<TCaseRecord> disposalProcess) {
        StringBuilder sb = new StringBuilder();
        sb.append("你是一位专业的应急管理文案专家和精通公文排版的助手。\n");
        sb.append("你的任务是根据我提供的【原始数据】，生成一份结构严谨、语言正式的应急处置总结汇报。\n\n");

        sb.append("**严格要求：**\n");
        sb.append("1. **格式**: 必须严格使用Markdown语法。\n");
        sb.append("2. **结构**: 报告必须包含以下五个部分，请使用Markdown的二级标题（##）来组织：\n");
        sb.append("   - ## 一、事件基本情况\n");
        sb.append("   - ## 二、应急处置过程\n");
        sb.append("   - ## 三、处置成效\n");
        sb.append("   - ## 四、存在问题\n");
        sb.append("   - ## 五、工作建议\n");
        sb.append("3. **内容**: 所有报告内容都必须基于下方提供的【原始数据】进行阐述和总结，不可凭空捏造。若某部分缺少数据，请写“暂无相关信息”。\n");
        sb.append("4. **文风**: 语言必须正式、客观，符合政府公文风格。\n");
        sb.append("5. **字数**: 全文不少于500字。\n\n");

        sb.append("---\n");
        sb.append("**【原始数据】**\n\n");

        sb.append("### 事件基本信息\n");
        appendField(sb, "- **事件类型**", eventData.getCaseType());
        appendField(sb, "- **事件等级**", eventData.getCaseLevel());
        if (eventData.getCaseTime() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            appendField(sb, "- **发生时间**", sdf.format(eventData.getCaseTime()));
        }
        appendField(sb, "- **发生地点**", eventData.getCaseLocation());
        appendField(sb, "- **事件详情**", eventData.getCaseDetail());
        appendField(sb, "- **初步处置单位**", eventData.getHandleDeptName());
        sb.append("\n");

        if (disposalProcess != null && !disposalProcess.isEmpty()) {
            sb.append("### 应急处置过程记录\n");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            for (TCaseRecord record : disposalProcess) {
                sb.append("- **处置时间：**").append(sdf.format(record.getHandleTime())).append("\n");
                sb.append("  - **操作人：**").append(record.getOperator()).append("\n");
                sb.append("  - **处置内容：**").append(record.getHandleContent()).append("\n");
            }
        }
        sb.append("---\n\n");
        sb.append("请根据以上【原始数据】开始撰写完整的应急处置总结汇报。\n");

        return sb.toString();
    }

    private void appendField(StringBuilder sb, String label, String value) {
        if (value != null && !value.trim().isEmpty()) {
            sb.append(label).append("：").append(value).append("\n");
        }
    }
}
