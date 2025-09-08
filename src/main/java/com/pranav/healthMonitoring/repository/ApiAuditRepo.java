package com.pranav.healthMonitoring.repository;

import com.pranav.healthMonitoring.model.ApiAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApiAuditRepo extends JpaRepository<ApiAudit,Long> {
}
