package org.example.smart_house_v1.service;


import org.example.smart_house_v1.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

//  public User createUser(User user) {
//    return userRepository.save(user);
//  }
//
//  public Optional<User> findUserByEmail(String email) {
//    return userRepository.findUserByEmail(email);
//  }
}
