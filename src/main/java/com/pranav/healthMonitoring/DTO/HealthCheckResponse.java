package com.pranav.healthMonitoring.DTO;

import com.pranav.healthMonitoring.model.ApiMaster;
import lombok.Data;

import java.time.Instant;

@Data
public class HealthCheckResponse {
    private Boolean success;
    private Long latency;
    private Integer respCode;
    private String apiMasterName;
}
