package org.example.smart_house_v1.repository;

import java.util.List;
import java.util.Optional;
import org.example.smart_house_v1.entities.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {
  Optional<Device> findByDeviceName(String deviceName);
  List<Device> findByRoomId(Long roomId);
//  Device updateDevice(Device device);
//  void deleteDevice(Device device);
//  List<Device> getAllDevices();
}
