package com.example.swigger.model;

import jakarta.persistence.*;
import lombok.Data;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "roles")
@Data
public class Role implements GrantedAuthority {

  @Id
  private String id;
  private String name;

  @OneToMany(fetch = FetchType.EAGER)
  @JoinColumn(name = "allowed_snack_type_id")
  private List<SnackType> allowedSnackTypes;

  @ElementCollection
  @MapKeyColumn(name = "name")
  @Column(name = "capability_value")
  @CollectionTable(name = "role_capabilities", joinColumns = @JoinColumn(name = "role_id"))
  Map<String, Boolean> capabilities = new HashMap<>();

  @Override
  public @Nullable String getAuthority() {
    return "";
  }
}
