package com.example.swigger.repository;

import com.example.swigger.model.ConsumptionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ConsumptionLogRepository extends JpaRepository<ConsumptionLog, String>,
  JpaSpecificationExecutor<ConsumptionLog> {
}
