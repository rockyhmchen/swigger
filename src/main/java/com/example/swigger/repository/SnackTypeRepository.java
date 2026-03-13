package com.example.swigger.repository;

import com.example.swigger.model.SnackType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SnackTypeRepository extends JpaRepository<SnackType, Integer>, JpaSpecificationExecutor<SnackType> {
}
