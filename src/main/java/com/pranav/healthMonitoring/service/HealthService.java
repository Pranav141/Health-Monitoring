package com.pranav.healthMonitoring.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pranav.healthMonitoring.DTO.ApiMasterRequest;
import com.pranav.healthMonitoring.DTO.HealthCheckResponse;
import com.pranav.healthMonitoring.enums.HttpMethodEnum;
import com.pranav.healthMonitoring.model.ApiAudit;
import com.pranav.healthMonitoring.model.ApiMaster;
import com.pranav.healthMonitoring.repository.ApiAuditRepo;
import com.pranav.healthMonitoring.repository.ApiMasterRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;

@Service
@RequiredArgsConstructor
public class HealthService {
    private final ApiMasterRepo apiMasterRepo;
    private final ApiAuditRepo apiAuditRepo;
    private final RestTemplate template;
    public boolean createApi(ApiMasterRequest request) throws JsonProcessingException {
        String endpoint = request.getApiEndpoint();
        ApiMaster api = new ApiMaster();
        api.setApiName(request.getApiName());
        api.setApiEndpoint(endpoint);
        api.setBody(request.getBody());
        api.setMethod(request.getMethod());
        ObjectMapper objectMapper = new ObjectMapper();
        api.setHeaders(objectMapper.writeValueAsString(request.getHeaders()));
        apiMasterRepo.save(api);
        return true;
    }
//    @Scheduled(fixedDelay = 10000)
    public List<HealthCheckResponse> getHealthScore() throws ExecutionException, InterruptedException {
        //will query the api master and get all the endpoints 
        //iterate over them and make api calls to them
        //calculate the latency and return that
        List<HealthCheckResponse> latencyList = new ArrayList<>();
        List<ApiMaster> apiList = apiMasterRepo.findAll();
        ExecutorService executor = Executors.newCachedThreadPool();
        List<Future<ApiAudit>> futureList = new ArrayList<>();
        for (ApiMaster api : apiList) {

            Callable<ApiAudit> task =  callApi(api);
            Future<ApiAudit> future = executor.submit(task);
            futureList.add(future);
//            ApiAudit res = callApi(api);

        }

        for(Future<ApiAudit> future : futureList){
            ApiAudit res = future.get();
            apiAuditRepo.save(res);
            HealthCheckResponse response = new HealthCheckResponse();
            response.setApiMasterName(res.getApiMaster().getApiName());
            response.setRespCode(res.getRespCode());
            response.setLatency(res.getLatency());
            response.setSuccess(res.getRespCode() == 200);
            latencyList.add(response);
        }
        executor.shutdown();
        return latencyList;
    }

    public Callable<ApiAudit> callApi(ApiMaster api){
        return () -> {
            ApiAudit response = new ApiAudit();
            try{
                response.setApiMaster(api);
                HttpMethodEnum methodEnum = api.getMethod();
                HttpMethod method = HttpMethod.valueOf(methodEnum.toString());
                ObjectMapper objectMapper = new ObjectMapper();
//                System.out.println(objectMapper.writeValueAsString());
                Map<String, String> headerMap = objectMapper.readValue(api.getHeaders(), new TypeReference<Map<String, String>>() {});
                HttpHeaders httpHeaders = new HttpHeaders();
                httpHeaders.setAll(headerMap);
                HttpEntity<String> entity = new HttpEntity<>(api.getBody(), httpHeaders);
                Instant startTime = Instant.now();
                ResponseEntity<Object> exchange = template.exchange(api.getApiEndpoint(), method, entity, Object.class);
                Instant endTime = Instant.now();
                Duration latency = Duration.between(startTime,endTime);
                response.setLatency(latency.toMillis());
                response.setRespCode(exchange.getStatusCode().value());
                response.setReqTimestamp(LocalDateTime.ofInstant(startTime,ZoneId.of("Asia/Kolkata")));
                response.setRespTimestamp(LocalDateTime.ofInstant(endTime,ZoneId.of("Asia/Kolkata")));
            }catch (HttpClientErrorException e) {
                // Handle 4xx errors
                response.setRespCode(e.getStatusCode().value());
                response.setErrMsg(e.getLocalizedMessage());
                System.err.println("Client error: " + e.getStatusCode() + " - " + e.getLocalizedMessage());
            } catch (HttpServerErrorException e) {
                // Handle 5xx errors
                response.setRespCode(e.getStatusCode().value());
                response.setErrMsg(e.getLocalizedMessage());
                System.err.println("Server error: " + e.getStatusCode() + " - " + e.getLocalizedMessage());
            } catch (ResourceAccessException e){
                response.setRespCode(500);
                response.setErrMsg(e.getLocalizedMessage());
            }
            finally {
                return response;
            }
        };
    }
}
