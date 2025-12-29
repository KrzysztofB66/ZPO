package org.example.smart_house_v1.service;


import org.example.smart_house_v1.entities.House;
import org.example.smart_house_v1.entities.Room;
import org.example.smart_house_v1.repository.HouseRepository;
import org.example.smart_house_v1.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class RoomService {

  private final RoomRepository roomRepository;
  private final HouseRepository houseRepository;

  public RoomService(RoomRepository roomRepository, HouseRepository houseRepository) {
    this.roomRepository = roomRepository;
    this.houseRepository = houseRepository;
  }

  public Room addRoomToHouse(Long houseId, Room room) {
    House house = houseRepository.findById(houseId)
            .orElseThrow(() -> new RuntimeException("House not found"));

    room.setHouse(house);
    return roomRepository.save(room);
  }

  public void removeRoom(Long roomId) {
    roomRepository.deleteById(roomId);
  }

  public List<Room> getRoomsByHouse(Long houseId) {
    return roomRepository.findAll()
            .stream()
            .filter(r -> r.getHouse().getId().equals(houseId))
            .toList();
  }

  public Room renameRoom(Long roomId, String name) {
    Room room = roomRepository.findById(roomId)
            .orElseThrow(() -> new RuntimeException("Room not found"));
    room.setName(name);
    return room;
  }
}

