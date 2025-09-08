package com.pranav.healthMonitoring.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Duration;
import java.time.LocalDateTime;

@Data
@Entity
public class ApiAudit {
    //api_id,req_time,resp_time,resp_code,latency
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column( updatable = false)
    private LocalDateTime reqTimestamp;
    @Column(updatable = false)
    private LocalDateTime respTimestamp;
    @Column(nullable = false, updatable = false)
    private Integer respCode;

    @Column(updatable = false)
    private Long latency;

    @Column(updatable = false)
    private String errMsg;

    @ManyToOne
    @JoinColumn(name = "api_master_id", nullable = false)
    private ApiMaster apiMaster;

}
