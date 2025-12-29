package org.example.smart_house_v1.repository;

import java.util.List;
import java.util.Optional;
import org.example.smart_house_v1.entities.House;
import org.example.smart_house_v1.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HouseRepository extends JpaRepository<House, Long> {
  Optional<House> getHouseByUserEmail(String email);
  List<House> findByUser(User user);
  List<House> findByUserId(Long userId);
//  House updateHouse(House house);
//  void deleteHouse(House house);
//  List<House> getAllHouses();
}
