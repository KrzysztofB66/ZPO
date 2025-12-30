package org.example.smart_house_v1.DTO;

import org.example.smart_house_v1.entities.Device;
import org.example.smart_house_v1.entities.Light;
import org.example.smart_house_v1.entities.TV;
import org.example.smart_house_v1.entities.Thermostat;

public class DeviceMapper {

    private DeviceMapper() {}

    public static DeviceDto toDto(Device device) {
        Integer temperature = null;
        Integer brightness = null;
        Integer volume = null;

        if (device instanceof Thermostat t) {
            temperature = t.getTemperature();
        } else if (device instanceof Light l) {
            brightness = l.getBrightness();
        } else if (device instanceof TV tv) {
            volume = tv.getVolume();
        }

        return new DeviceDto(
                device.getId(),
                device.getDeviceName(),
                device.getClass().getSimpleName(),
                device.getDeviceState().name(),
                temperature,
                brightness,
                volume
        );
    }

}