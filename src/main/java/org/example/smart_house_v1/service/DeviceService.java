package org.example.smart_house_v1.service;

import jakarta.transaction.Transactional;
import org.example.smart_house_v1.entities.Device;
import org.example.smart_house_v1.entities.HouseMode;
import org.example.smart_house_v1.entities.Room;
import org.example.smart_house_v1.repository.DeviceRepository;
import org.example.smart_house_v1.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class DeviceService {

  private final DeviceRepository deviceRepository;
  private final RoomRepository roomRepository;

  public DeviceService(DeviceRepository deviceRepository, RoomRepository roomRepository) {
    this.deviceRepository = deviceRepository;
    this.roomRepository = roomRepository;
  }

  public Device executeCommand(Long deviceId, String command) {
    Device device = deviceRepository.findById(deviceId)
            .orElseThrow(() -> new RuntimeException("Device not found"));

    device.executeCommand(command);
    return device;
  }

  public Device addDeviceToRoom(Long roomId, Device device) {
    Room room = roomRepository.findById(roomId)
            .orElseThrow(() -> new RuntimeException("Room not found"));

    room.addDevice(device);
    return deviceRepository.save(device);
  }

  public void removeDevice(Long deviceId) {
    deviceRepository.deleteById(deviceId);
  }

  public Device renameDevice(Long deviceId, String newName) {
    Device device = deviceRepository.findById(deviceId)
            .orElseThrow(() -> new RuntimeException("Device not found"));
    device.setDeviceName(newName);
    return device;
  }

  public List<Device> getDevicesByRoom(Long roomId) {
    return deviceRepository.findByRoomId(roomId);
  }

  public void applyMode(Long houseId, HouseMode mode) {
    List<Device> devices = deviceRepository.findByHouseId(houseId);

    for (Device d : devices) {
      d.applyMode(mode);
      deviceRepository.save(d);
    }
  }

}
