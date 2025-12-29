package org.example.smart_house_v1.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
@DiscriminatorValue("LIGHT")
public class Light extends Device {
    @Column
    private int brightness = 50;

    @Override
    protected void applyCommand(String command) {
        switch (command.toLowerCase()) {
            case "on" -> turnOn();
            case "off" -> turnOff();
            case "brighten" -> brightness = Math.min(brightness + 10, 100);
            case "dim" -> brightness = Math.max(brightness - 10, 0);
        }
    }
}


