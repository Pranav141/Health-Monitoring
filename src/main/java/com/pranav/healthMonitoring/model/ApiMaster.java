package com.pranav.healthMonitoring.model;

import com.pranav.healthMonitoring.enums.HttpMethodEnum;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.util.MultiValueMap;

import java.util.List;


//we can add headers for those api where we have provision of api keys
@Data
@Entity
public class ApiMaster {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,nullable = false)
    private String apiEndpoint;

    @Column(unique = true,nullable = false)
    private String apiName;

    @Enumerated(EnumType.STRING) // stores enum name as string in DB
    @Column(nullable = false)
    private HttpMethodEnum method = HttpMethodEnum.GET;

    @Column(columnDefinition = "TEXT")
    private String headers;

    @Column(columnDefinition = "TEXT")
    private String body;


    @OneToMany(mappedBy = "apiMaster", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ApiAudit> apiAuditList;
}
