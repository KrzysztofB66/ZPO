package org.example.smart_house_v1.config;

import org.example.smart_house_v1.service.HouseScheduleService;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
@EnableScheduling
public class SchedulerConfig {

    private final HouseScheduleService scheduleService;

    public SchedulerConfig(HouseScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @Scheduled(cron = "0 * * * * *")
    public void checkSchedules() {
        scheduleService.executeSchedules(LocalTime.now().withSecond(0));
    }
}
