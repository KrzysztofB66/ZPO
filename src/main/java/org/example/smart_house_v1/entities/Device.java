package org.example.smart_house_v1.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@DiscriminatorValue("DEVICE")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "device_type")
@Data
@NoArgsConstructor
public abstract class Device {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String deviceName;

  @Enumerated(EnumType.STRING)
  private DeviceState deviceState = DeviceState.OFF;

  protected void turnOn() {
    this.deviceState = DeviceState.ON;
  }

  protected void turnOff() {
    this.deviceState = DeviceState.OFF;
  }

  public final void executeCommand(String command) {
    if (deviceState == DeviceState.OFF && !"on".equalsIgnoreCase(command)) {
      throw new IllegalStateException("Device is OFF");
    }
    applyCommand(command);
  }

  protected abstract void applyCommand(String command);
}



