package com.ruoyi.system.domain.dto;

import com.ruoyi.system.domain.TCaseToday;
import com.ruoyi.system.domain.overflow.TCaseRecord;

import java.util.List;

public class AIReportRequest {

    private TCaseToday eventData;

    private List<TCaseRecord> disposalProcess;

    public TCaseToday getEventData() {
        return eventData;
    }

    public void setEventData(TCaseToday eventData) {
        this.eventData = eventData;
    }

    public List<TCaseRecord> getDisposalProcess() {
        return disposalProcess;
    }

    public void setDisposalProcess(List<TCaseRecord> disposalProcess) {
        this.disposalProcess = disposalProcess;
    }
}
