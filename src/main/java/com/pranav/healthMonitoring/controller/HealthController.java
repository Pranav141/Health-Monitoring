package com.pranav.healthMonitoring.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.pranav.healthMonitoring.DTO.ApiMasterRequest;
import com.pranav.healthMonitoring.DTO.HealthCheckResponse;
import com.pranav.healthMonitoring.service.HealthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/monitor")
@RequiredArgsConstructor
public class HealthController {
    private final HealthService healthService;
    @PostMapping("/create")
    public boolean createApi(@RequestBody ApiMasterRequest request) throws JsonProcessingException {

        return healthService.createApi(request);
    }

    @GetMapping("/get-health-score")
    public List<HealthCheckResponse> getHealthScore() throws  ExecutionException, InterruptedException {
        return healthService.getHealthScore();
    }
}
