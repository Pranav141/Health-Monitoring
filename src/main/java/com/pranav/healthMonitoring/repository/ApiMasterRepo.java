package com.pranav.healthMonitoring.repository;

import com.pranav.healthMonitoring.model.ApiMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApiMasterRepo extends JpaRepository<ApiMaster,Long> {
}
