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
public abstract class Device implements ModeAware {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String deviceName;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private DeviceState deviceState = DeviceState.OFF;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "room_id", nullable = false)
  private Room room;

  protected void turnOn() {
    this.deviceState = DeviceState.ON;
  }

  protected void turnOff() {
    this.deviceState = DeviceState.OFF;
  }

  public final void executeCommand(String command) {

    if ("off".equalsIgnoreCase(command)) {
      turnOff();
      return;
    }

    if ("on".equalsIgnoreCase(command)) {
      turnOn();
      return;
    }

    if (deviceState == DeviceState.OFF) {
      throw new IllegalStateException("Device is OFF");
    }

    applyCommand(command);
  }

  public void executeCommandOff() {
    turnOff();
  }

  protected abstract void applyCommand(String command);

  @Override
  public void applyMode(HouseMode mode) {
    if (mode == HouseMode.AWAY || mode == HouseMode.NIGHT) {
      turnOff();
    }
  }

}
