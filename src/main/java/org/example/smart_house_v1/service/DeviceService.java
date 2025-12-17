package org.example.smart_house_v1.service;

import jakarta.transaction.Transactional;
import org.example.smart_house_v1.entities.Device;
import org.example.smart_house_v1.repository.DeviceRepository;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class DeviceService {

  private final DeviceRepository deviceRepository;

  public DeviceService(DeviceRepository deviceRepository) {
    this.deviceRepository = deviceRepository;
  }

  public Device executeCommand(Long id, String command) {
    Device device = deviceRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Device not found"));

    device.executeCommand(command);
    return device;
  }
}