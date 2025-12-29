package org.example.smart_house_v1.service;

import java.util.Optional;
import org.example.smart_house_v1.entities.User;
import org.example.smart_house_v1.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public User findById(Long id) {
    return userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));
  }

  public User createUser(User user) {
    return userRepository.save(user);
  }


//  public User createUser(User user) {
//    return userRepository.save(user);
//  }
//
//  public Optional<User> findUserByEmail(String email) {
//    return userRepository.findUserByEmail(email);
//  }
}
