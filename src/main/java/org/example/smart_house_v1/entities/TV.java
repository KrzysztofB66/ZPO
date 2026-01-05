package org.example.smart_house_v1.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
@DiscriminatorValue("TV")
public class TV extends Device {
  @Column
  private int volume = 10;

  @Override
  protected void applyCommand(String command) {
    switch (command.toLowerCase()) {
      case "on" -> turnOn();
      case "off" -> turnOff();
      case "volume_up" -> volume++;
      case "volume_down" -> volume--;
      default -> throw new IllegalArgumentException("Unknown TV command");
    }
  }

  @Override
  public void applyMode(HouseMode mode) {
    switch (mode) {
      case MOVIE -> {
        turnOn();
        setVolume(15);
      }
      default -> turnOff();
    }
  }

}


