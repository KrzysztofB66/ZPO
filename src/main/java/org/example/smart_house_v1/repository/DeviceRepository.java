package org.example.smart_house_v1.repository;

import java.util.List;
import java.util.Optional;
import org.example.smart_house_v1.entities.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {
  Optional<Device> findByDeviceName(String deviceName);

  List<Device> findByRoomId(Long roomId);

  @Query("SELECT d FROM Device d JOIN d.room r WHERE r.house.id = :houseId")
  List<Device> findByHouseId(@Param("houseId") Long houseId);

  @Modifying(clearAutomatically = true)
  @Query("UPDATE Device d SET d.deviceState = 'OFF' WHERE d.room.house.id = :houseId")
  int turnOffAllDevicesInHouse(@Param("houseId") Long houseId);

  @Query("SELECT COUNT(d) FROM Device d JOIN d.room r WHERE r.house.id = :houseId")
  long countDevicesInHouse(@Param("houseId") Long houseId);

//  Device updateDevice(Device device);
//  void deleteDevice(Device device);
//  List<Device> getAllDevices();
}
