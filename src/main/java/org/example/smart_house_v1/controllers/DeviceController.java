package org.example.smart_house_v1.controllers;

import org.example.smart_house_v1.service.DeviceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @PostMapping("/{id}/command")
    public String sendCommand(
            @PathVariable Long id,
            @RequestBody String command
    ) {
        deviceService.executeCommand(id, command);
        return "Command executed";
    }
}
