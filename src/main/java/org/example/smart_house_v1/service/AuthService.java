package org.example.smart_house_v1.service;

import org.example.smart_house_v1.DTO.AuthResponse;
import org.example.smart_house_v1.DTO.LoginRequest;
import org.example.smart_house_v1.DTO.RegisterRequest;
import org.example.smart_house_v1.config.security.JwtService;
import org.example.smart_house_v1.entities.User;
import org.example.smart_house_v1.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;

  public AuthService(UserRepository userRepository,
      PasswordEncoder passwordEncoder,
      JwtService jwtService,
      AuthenticationManager authenticationManager) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
    this.authenticationManager = authenticationManager;
  }

  public AuthResponse register(RegisterRequest req) {
    if (userRepository.existsByEmail(req.email())) {
      throw new IllegalArgumentException("Email already in use");
    }

    User user = new User(req.email(), req.name(), req.surname());
    user.setPassword(passwordEncoder.encode(req.password()));

    userRepository.save(user);

    String token = jwtService.generateToken(user.getEmail());
    return new AuthResponse(token);
  }

  public AuthResponse login(LoginRequest req) {
    authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(req.email(), req.password())
    );

    String token = jwtService.generateToken(req.email());
    return new AuthResponse(token);
  }
}
