package com.example.swigger.service;

import com.example.swigger.model.Snack;
import com.example.swigger.model.User;
import com.example.swigger.repository.RoleRepository;
import com.example.swigger.repository.SnackRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SnackService {

  private final SnackRepository snackRepository;
  private final RoleRepository roleRepository;

  public SnackService(SnackRepository snackRepository, RoleRepository roleRepository) {
    this.snackRepository = snackRepository;
    this.roleRepository = roleRepository;
  }

  public List<Snack> getAllSnacks(final User loggedInUser) {
    var role = loggedInUser.getRole();
    var snackTypes = role.getAllowedSnackTypes();
    return snackRepository.findByTypeIn(snackTypes);
  }
}
