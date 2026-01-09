package org.example.smart_house_v1.controllers;

import org.example.smart_house_v1.DTO.*;
import org.example.smart_house_v1.entities.House;
import org.example.smart_house_v1.service.HouseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/houses")
@CrossOrigin(origins = "http://localhost:5173")
public class HouseController {

    private final HouseService houseService;

    public HouseController(HouseService houseService) {
        this.houseService = houseService;
    }

    @GetMapping("/{userId}")
    public List<HouseDto> getUserHouses(@PathVariable Long userId) {
        return houseService.getHousesByUser(userId)
                .stream()
                .map(HouseMapper::toDto)
                .toList();
    }

    @PostMapping("/{userId}")
    public HouseDto createHouse(
            @PathVariable Long userId,
            @RequestBody CreateHouseRequest request
    ) {
        return HouseMapper.toDto(
                houseService.createHouse(userId, request.name())
        );
    }

    @PutMapping("/{houseId}")
    public HouseDto renameHouse(
            @PathVariable Long houseId,
            @RequestBody RenameHouseRequest request
    ) {
        return HouseMapper.toDto(
                houseService.renameHouse(houseId, request.name())
        );
    }

    @DeleteMapping("/{houseId}")
    public void deleteHouse(@PathVariable Long houseId) {
        houseService.deleteHouse(houseId);
    }

    @PostMapping("/{houseId}/night-mode")
    public HouseDto nightMode(@PathVariable Long houseId) {
        return HouseMapper.toDto(
                houseService.nightMode(houseId)
        );
    }

    @PostMapping("/{houseId}/mode")
    public HouseDto setMode(
            @PathVariable Long houseId,
            @RequestBody SetHouseModeRequest request
    ) {
        return HouseMapper.toDto(
                houseService.setMode(houseId, request.mode())
        );
    }


}
