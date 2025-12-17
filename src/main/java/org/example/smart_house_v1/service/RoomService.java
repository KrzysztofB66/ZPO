package org.example.smart_house_v1.service;

import org.example.smart_house_v1.repository.RoomRepository;
import org.springframework.stereotype.Service;

@Service
public class RoomService {

  private final RoomRepository roomRepository;


  public RoomService(RoomRepository roomRepository) {
    this.roomRepository = roomRepository;
  }
}
