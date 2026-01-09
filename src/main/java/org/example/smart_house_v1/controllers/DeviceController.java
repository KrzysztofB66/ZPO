package org.example.smart_house_v1.controllers;

import org.example.smart_house_v1.DTO.*;
import org.example.smart_house_v1.entities.Device;
import org.example.smart_house_v1.entities.Light;
import org.example.smart_house_v1.entities.TV;
import org.example.smart_house_v1.entities.Thermostat;
import org.example.smart_house_v1.service.DeviceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/rooms/{roomId}/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping
    public List<DeviceDto> getDevices(@PathVariable Long roomId) {
        return deviceService.getDevicesByRoom(roomId)
                .stream()
                .map(DeviceMapper::toDto)
                .toList();
    }

    @PostMapping
    public DeviceDto addDevice(
            @PathVariable Long roomId,
            @RequestBody CreateDeviceRequest request
    ) {
        Device device = switch (request.type()) {
            case "LIGHT" -> new Light();
            case "TV" -> new TV();
            case "THERMOSTAT" -> new Thermostat();
            default -> throw new IllegalArgumentException("Unknown device type");
        };

        device.setDeviceName(request.name());
        return DeviceMapper.toDto(deviceService.addDeviceToRoom(roomId, device));
    }

    @PutMapping("/{deviceId}")
    public DeviceDto renameDevice(
            @PathVariable Long deviceId,
            @RequestBody RenameDeviceRequest request
    ) {
        return DeviceMapper.toDto(
                deviceService.renameDevice(deviceId, request.name())
        );
    }

    @DeleteMapping("/{deviceId}")
    public void deleteDevice(@PathVariable Long deviceId) {
        deviceService.removeDevice(deviceId);
    }

    @PostMapping("/{deviceId}/command")
    public DeviceDto sendCommand(
            @PathVariable Long deviceId,
            @RequestBody DeviceCommandRequest request
    ) {
        return DeviceMapper.toDto(
                deviceService.executeCommand(deviceId, request.command())
        );
    }

}

