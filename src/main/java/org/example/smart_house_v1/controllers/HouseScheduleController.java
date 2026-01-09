package org.example.smart_house_v1.controllers;

import lombok.RequiredArgsConstructor;
import org.example.smart_house_v1.DTO.ScheduleRequest;
import org.example.smart_house_v1.DTO.ScheduleResponse;
import org.example.smart_house_v1.entities.House;
import org.example.smart_house_v1.entities.HouseSchedule;
import org.example.smart_house_v1.repository.HouseRepository;
import org.example.smart_house_v1.repository.HouseScheduleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/houses")
@RequiredArgsConstructor
public class HouseScheduleController {

    private final HouseScheduleRepository scheduleRepository;
    private final HouseRepository houseRepository;

    @GetMapping("/{houseId}/schedules")
    public List<ScheduleResponse> getSchedules(@PathVariable Long houseId) {
        return scheduleRepository.findByHouseId(houseId).stream()
                .map(s -> new ScheduleResponse(
                        s.getId(),
                        s.getTime(),
                        s.getMode()
                ))
                .toList();
    }



    @PostMapping("/{houseId}/schedules")
    public ScheduleResponse addSchedule(
            @PathVariable Long houseId,
            @RequestBody ScheduleRequest request
    ) {
        House house = houseRepository.findById(houseId)
                .orElseThrow(() -> new RuntimeException("House not found"));

        HouseSchedule schedule = new HouseSchedule(
                request.time(),
                request.mode(),
                house
        );

        HouseSchedule saved = scheduleRepository.save(schedule);

        return new ScheduleResponse(
                saved.getId(),
                saved.getTime(),
                saved.getMode()
        );
    }



    @DeleteMapping("/{houseId}/schedules/{scheduleId}")
    public void deleteSchedule(@PathVariable Long houseId, @PathVariable Long scheduleId) {
        HouseSchedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));

        if (!schedule.getHouse().getId().equals(houseId)) {
            throw new RuntimeException("Schedule does not belong to this house");
        }

        scheduleRepository.delete(schedule);
    }

}

