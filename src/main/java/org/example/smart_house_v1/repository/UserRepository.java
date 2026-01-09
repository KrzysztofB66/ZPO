package org.example.smart_house_v1.repository;

import java.util.List;
import java.util.Optional;
import org.example.smart_house_v1.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByEmail(String email);
  boolean existsByEmail(String email);
//  void deleteUser(User user);
//  User updateUser(User user);
//  List<User> getAllUsers();
}
