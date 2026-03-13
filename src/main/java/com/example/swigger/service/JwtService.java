package com.example.swigger.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.example.swigger.model.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class JwtService {

  public String generateToken(final User user) {
    var now = LocalDateTime.now();
    var expirationDate = createdExpirationDate(now, 15);

    return JWT.create()
      .withSubject(user.getId())
      .withExpiresAt(expirationDate.toInstant(ZoneOffset.UTC))
      .withIssuer("swigger")
      .withIssuedAt(now.toInstant(ZoneOffset.UTC))
      .withNotBefore(now.toInstant(ZoneOffset.UTC))
      .sign(Algorithm.HMAC256("test"));
  }

  public String verifyToken(final String token) {
    var verifier = JWT.require(Algorithm.HMAC256("test"))
      .withIssuer("swigger")
      .build();
    var decodedToken = verifier.verify(token);
    return decodedToken.getSubject();
  }

  private LocalDateTime createdExpirationDate(final LocalDateTime now, final int lastMinutes) {
    return now.plusMinutes(lastMinutes);
  }
}
