package org.example.smart_house_v1.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@DiscriminatorValue("THERMOSTAT")
public class Thermostat extends Device {

    @Column
    private int temperature = 20;

    @Override
    protected void applyCommand(String command) {
        switch (command.toLowerCase()) {
            case "on" -> turnOn();
            case "off" -> turnOff();
            default -> {
                if (command.startsWith("set ")) {
                    temperature = Integer.parseInt(command.substring(4));
                } else {
                    throw new IllegalArgumentException("Unknown thermostat command");
                }
            }
        }
    }

    @Override
    public void applyMode(HouseMode mode) {
        switch (mode) {
            case NIGHT -> {
                turnOn();
                setTemperature(18);
            }
            case HOME -> {
                turnOn();
                setTemperature(22);
            }
            case AWAY -> {
                turnOff();
                setTemperature(16);
            }
            case ECO -> {
                turnOn();
                setTemperature(19);
            }
        }
    }

}


