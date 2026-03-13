package com.example.swigger.repository;

import com.example.swigger.model.Snack;
import com.example.swigger.model.SnackType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Collection;
import java.util.List;

public interface SnackRepository extends JpaRepository<Snack, String>, JpaSpecificationExecutor<Snack> {

  List<Snack> findByTypeIn(Collection<SnackType> types);
}
