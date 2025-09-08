package com.pranav.healthMonitoring.DTO;

import com.pranav.healthMonitoring.enums.HttpMethodEnum;
import lombok.Data;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.util.Map;

@Data
public class ApiMasterRequest {
    private String apiEndpoint;
    private String apiName;

    private HttpMethodEnum method;

    private String body;

    private Map<String,String> headers;
}
