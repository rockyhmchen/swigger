package com.example.swigger.controller;

import com.example.swigger.model.Snack;
import com.example.swigger.model.User;
import com.example.swigger.service.SnackService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/snacks")
public class SnackController {

  private final SnackService snackService;

  public SnackController(SnackService snackService) {
    this.snackService = snackService;
  }

  @GetMapping
  public List<Snack> listAvailableSnacks() {
    var loggedInUser = (User) SecurityContextHolder.getContext()
      .getAuthentication()
      .getPrincipal();

    return snackService.getAllSnacks(loggedInUser);
  }
}
