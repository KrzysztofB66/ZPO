package org.example.smart_house_v1.service;

import org.example.smart_house_v1.repository.HouseRepository;
import org.springframework.stereotype.Service;

@Service
public class HouseService {

  private final HouseRepository houseRepository;

  public HouseService(HouseRepository houseRepository) {
    this.houseRepository = houseRepository;
  }
}
