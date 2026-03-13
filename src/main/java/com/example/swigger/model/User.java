package com.example.swigger.model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class User implements UserDetails {

  @Id
  private String id;

  private String name;

  @Column(unique = true)
  private String email;

  @ManyToOne(fetch = FetchType.EAGER)
  private Role role;

  private String password;

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return List.of(() -> this.role.getName());
  }

  @Override
  public String getUsername() {
    return this.email;
  }

}
