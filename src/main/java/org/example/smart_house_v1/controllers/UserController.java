package org.example.smart_house_v1.controllers;

import org.example.smart_house_v1.entities.User;
import org.example.smart_house_v1.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController("user")
@RequestMapping("/users")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping("/{id}/night-mode")
  public String nightMode(@PathVariable Long id) {
    User user = userService.findById(id);
    user.nightMode();
    return "Night mode activated for user " + user.getName();
  }
}
