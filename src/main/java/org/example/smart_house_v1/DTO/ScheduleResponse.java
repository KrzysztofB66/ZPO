package org.example.smart_house_v1.DTO;

import org.example.smart_house_v1.entities.HouseMode;
import java.time.LocalTime;

public record ScheduleResponse(
        Long id,
        LocalTime time,
        HouseMode mode
) {}
