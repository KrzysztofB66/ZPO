package org.example.smart_house_v1.service;

import org.example.smart_house_v1.repository.DeviceRepository;
import org.springframework.stereotype.Service;

@Service
public class DeviceService {

  private final DeviceRepository deviceRepository;

  public DeviceService(DeviceRepository deviceRepository) {
    this.deviceRepository = deviceRepository;
  }


}
