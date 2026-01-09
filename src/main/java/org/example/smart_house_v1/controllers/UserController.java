package org.example.smart_house_v1.controllers;

import org.example.smart_house_v1.DTO.UserDto;
import org.example.smart_house_v1.entities.User;
import org.example.smart_house_v1.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("http://localhost:5173")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping("/{id}")
  public UserDto getUser(@PathVariable Long id) {
    User u = userService.findById(id);
    return new UserDto(u.getEmail(), u.getName(), u.getPassword());
  }
}

