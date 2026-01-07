package org.example.smart_house_v1.controllers;

import lombok.RequiredArgsConstructor;
import org.example.smart_house_v1.entities.HouseSchedule;
import org.example.smart_house_v1.repository.HouseScheduleRepository;
import org.example.smart_house_v1.service.DeviceService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ScheduleRunner {

    private final HouseScheduleRepository scheduleRepository;
    private final DeviceService deviceService;

    @Scheduled(fixedRate = 60000)
    public void runSchedules() {
        LocalTime now = LocalTime.now().truncatedTo(ChronoUnit.MINUTES);
        List<HouseSchedule> schedules = scheduleRepository.findByTimeAndEnabled(now, true);

        for (HouseSchedule schedule : schedules) {
            Long houseId = schedule.getHouse().getId();
            System.out.println("Wykonuję harmonogram: " + schedule.getMode() + " dla domu " + houseId);

            deviceService.applyMode(houseId, schedule.getMode());
        }
    }
}
