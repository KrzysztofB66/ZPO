package org.example.smart_house_v1.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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

  @ManyToOne
  private House house;

  @OneToMany
  private List<Device> devices;


  public List<Device> addDevice(Device device) {
    devices.add(device);
    return devices;
  }

  public List<Device> removeDevice(Device device) {
    if(!devices.contains(device)){
      return devices;
    }
    devices.remove(device);
    return devices;
  }

  public void turnOffAllDevices() {
    if (devices != null) {
      devices.forEach(d -> d.executeCommand("off"));
    }
  }

}
