package org.example.smart_house_v1.controllers;

import org.example.smart_house_v1.service.UserService;
import org.springframework.web.bind.annotation.RestController;

@RestController("user")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }
}
