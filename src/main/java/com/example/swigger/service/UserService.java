package com.example.swigger.service;

import com.example.swigger.model.User;
import com.example.swigger.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  public User loadUserByUsername(final String username) throws UsernameNotFoundException {
    var found = userRepository.findByEmail(username);
    if (found.isEmpty()) {
      throw new UsernameNotFoundException("Couldn't find user by the username: " + username);
    }

    return found.get();
  }

  public User loadUserByUserId(final String userId) throws UsernameNotFoundException {
    var found = userRepository.findById(userId);
    if (found.isEmpty()) {
      throw new IllegalStateException("Couldn't find user by the user ID: " + userId);
    }

    return found.get();
  }


}
