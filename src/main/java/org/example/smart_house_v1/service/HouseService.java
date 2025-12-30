  package org.example.smart_house_v1.service;

  import org.example.smart_house_v1.entities.*;
  import org.example.smart_house_v1.repository.DeviceRepository;
  import org.example.smart_house_v1.repository.HouseRepository;
  import org.example.smart_house_v1.repository.UserRepository;
  import org.springframework.stereotype.Service;
  import org.springframework.transaction.annotation.Transactional;

  import java.util.List;

  @Service
  @Transactional
  public class HouseService {

    private final HouseRepository houseRepository;
    private final UserRepository userRepository;
    private final DeviceRepository deviceRepository;

    public HouseService(HouseRepository houseRepository, UserRepository userRepository, DeviceRepository deviceRepository) {
      this.houseRepository = houseRepository;
      this.userRepository = userRepository;
      this.deviceRepository = deviceRepository;
    }

    public List<House> getHousesByUser(Long userId) {
      return houseRepository.findByUserId(userId);
    }

    public House createHouse(Long userId, String name) {
      User user = userRepository.findById(userId)
              .orElseThrow(() -> new RuntimeException("User not found"));

      House house = new House(name, user);
      return houseRepository.save(house);
    }

    public void deleteHouse(Long houseId) {
      House house = houseRepository.findById(houseId)
              .orElseThrow(() -> new RuntimeException("House not found with id: " + houseId));
      houseRepository.delete(house);
    }

    public House renameHouse(Long houseId, String name) {
      House house = houseRepository.findById(houseId)
              .orElseThrow(() -> new RuntimeException("House not found"));
      house.setName(name);
      return house;
    }

    @Transactional
    public House nightMode(Long houseId) {
      if (!houseRepository.existsById(houseId)) {
        throw new RuntimeException("House not found with id: " + houseId);
      }

      int updatedCount = deviceRepository.turnOffAllDevicesInHouse(houseId);

      System.out.println("Night mode activated for house " + houseId +
              ". Turned off " + updatedCount + " devices.");

      return houseRepository.findById(houseId)
              .orElseThrow(() -> new RuntimeException("House not found"));
    }

    @Transactional
    public House setMode(Long houseId, HouseMode mode) {
      House house = houseRepository.findByIdWithRoomsAndDevices(houseId)
              .orElseThrow(() -> new RuntimeException("House not found"));

      house.setMode(mode);
      return house;
    }

  }

