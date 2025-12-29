package org.example.smart_house_v1.DTO;

import org.example.smart_house_v1.entities.Room;

public class RoomMapper {

    private RoomMapper() {}

    public static RoomDto toDto(Room room) {
        return new RoomDto(
                room.getId(),
                room.getName()
        );
    }
}