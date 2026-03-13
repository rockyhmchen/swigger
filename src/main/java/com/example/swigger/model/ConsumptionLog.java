package com.example.swigger.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "consumption_logs")
@Data
public class ConsumptionLog {

  @Id
  private String id;

  private LocalDateTime timestamp;

  @ManyToOne
  private User user;

  private String action;

  @ManyToOne
  private Snack snack;

  private Integer quantity;
}
