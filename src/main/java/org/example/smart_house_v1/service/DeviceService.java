package org.example.smart_house_v1.service;

import jakarta.transaction.Transactional;
import org.example.smart_house_v1.DTO.DeviceCreateDto;
import org.example.smart_house_v1.entities.Device;
import org.example.smart_house_v1.entities.Light;
import org.example.smart_house_v1.entities.TV;
import org.example.smart_house_v1.entities.Thermostat;
import org.example.smart_house_v1.repository.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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

  public List<Device> getAllDevices() {
    return deviceRepository.findAll();
  }

  public Device getDevice(Long id) {
    return deviceRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Device not found"));
  }

  public Device createDevice(DeviceCreateDto dto) {
    Device device;

    switch (dto.type().toUpperCase()) {
      case "LIGHT" -> device = new Light();
      case "TV" -> device = new TV();
      case "THERMOSTAT" -> device = new Thermostat();
      default -> throw new IllegalArgumentException("Unknown device type: " + dto.type());
    }

    device.setDeviceName(dto.name());
    return deviceRepository.save(device);
  }
}