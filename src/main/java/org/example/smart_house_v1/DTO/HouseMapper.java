package org.example.smart_house_v1.DTO;

import org.example.smart_house_v1.entities.House;

public class HouseMapper {

    private HouseMapper() {}

    public static HouseDto toDto(House house) {
        return new HouseDto(
                house.getId(),
                house.getName()
        );
    }
}
