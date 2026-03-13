package com.example.swigger.service;

import com.example.swigger.controller.LoginController;
import com.example.swigger.model.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;

  public LoginService(AuthenticationManager authenticationManager, JwtService jwtService) {
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
  }

  public String login(final LoginController.LoginRequest loginRequest) {
    var authenticationRequest = UsernamePasswordAuthenticationToken.unauthenticated(loginRequest.username(), loginRequest.password());
    var authenticationResponse = authenticationManager.authenticate(authenticationRequest);
    var loggedInUser = (User) authenticationResponse.getPrincipal();

    return jwtService.generateToken(loggedInUser);
  }
}
