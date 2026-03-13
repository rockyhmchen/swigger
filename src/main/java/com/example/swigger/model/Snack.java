package com.example.swigger.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "snacks")
@Data
public class Snack {

  @Id
  private String id;

  private String name;

  @ManyToOne
  private SnackType type;

  private int quantity;

  private int minQuantity;

  private int maxQuantity;

  @OneToMany
  private List<ConsumptionLog> consumptionLogs;
}
