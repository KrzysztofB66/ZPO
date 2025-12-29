package org.example.smart_house_v1.DTO;

import org.example.smart_house_v1.entities.Device;

public class DeviceMapper {

    private DeviceMapper() {}

    public static DeviceDto toDto(Device device) {
        return new DeviceDto(
                device.getId(),
                device.getDeviceName(),
                device.getClass().getSimpleName(),
                device.getDeviceState().name()
        );
    }
}