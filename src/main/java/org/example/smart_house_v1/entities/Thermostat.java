package org.example.smart_house_v1.entities;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("THERMOSTAT")
public class Thermostat extends Device {

    private int temperature = 20;

    @Override
    protected void applyCommand(String command) {
        if (command.startsWith("set ")) {
            temperature = Integer.parseInt(command.substring(4));
        }
    }
}


