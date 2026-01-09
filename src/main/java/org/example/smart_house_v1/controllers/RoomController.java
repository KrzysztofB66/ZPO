package org.example.smart_house_v1.controllers;

import org.example.smart_house_v1.DTO.CreateRoomRequest;
import org.example.smart_house_v1.DTO.RenameRoomRequest;
import org.example.smart_house_v1.DTO.RoomDto;
import org.example.smart_house_v1.DTO.RoomMapper;
import org.example.smart_house_v1.entities.House;
import org.example.smart_house_v1.entities.Room;
import org.example.smart_house_v1.repository.HouseRepository;
import org.example.smart_house_v1.repository.RoomRepository;
import org.example.smart_house_v1.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/houses/{houseId}/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<RoomDto> getRooms(@PathVariable Long houseId) {
        return roomService.getRoomsByHouse(houseId)
                .stream()
                .map(RoomMapper::toDto)
                .toList();
    }

    @PostMapping
    public RoomDto addRoom(
            @PathVariable Long houseId,
            @RequestBody CreateRoomRequest request
    ) {
        Room room = new Room();
        room.setName(request.name());
        return RoomMapper.toDto(roomService.addRoomToHouse(houseId, room));
    }

    @PutMapping("/{roomId}")
    public RoomDto renameRoom(
            @PathVariable Long roomId,
            @RequestBody RenameRoomRequest request
    ) {
        return RoomMapper.toDto(
                roomService.renameRoom(roomId, request.name())
        );
    }

    @DeleteMapping("/{roomId}")
    public void deleteRoom(@PathVariable Long roomId) {
        roomService.removeRoom(roomId);
    }
}
