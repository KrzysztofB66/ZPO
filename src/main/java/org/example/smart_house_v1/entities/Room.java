package org.example.smart_house_v1.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Room {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;   // ← nazwa pokoju

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "house_id", nullable = false)
  private House house;

  @OneToMany(
          mappedBy = "room",
          cascade = CascadeType.ALL,
          orphanRemoval = true
  )
  private List<Device> devices = new ArrayList<>();

  public void addDevice(Device device) {
    devices.add(device);
    device.setRoom(this);
  }

  public void removeDevice(Device device) {
    devices.remove(device);
    device.setRoom(null);
  }

  public void turnOffAllDevices() {
    devices.forEach(d -> d.setDeviceState(DeviceState.OFF));
  }


}