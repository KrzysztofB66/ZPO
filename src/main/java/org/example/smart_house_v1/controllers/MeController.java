package org.example.smart_house_v1.controllers;

import org.example.smart_house_v1.DTO.MeDto;
import org.example.smart_house_v1.DTO.UserDto;
import org.example.smart_house_v1.entities.User;
import org.example.smart_house_v1.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;


@RestController
public class MeController {

  private final UserRepository userRepository;

  public MeController(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @GetMapping("/api/me")
  public MeDto me(Authentication auth) {
    String email = auth.getName();
    User user = userRepository.findByEmail(email).orElseThrow();
    return new MeDto(user.getId(), user.getEmail(), user.getName());
  }
}
