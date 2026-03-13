package com.example.swigger.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "snack_types")
@Data
public class SnackType {

  @Id
  private String id;

  private String name;
}

