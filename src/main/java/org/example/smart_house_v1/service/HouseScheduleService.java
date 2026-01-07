package org.example.smart_house_v1.service;

import lombok.RequiredArgsConstructor;
import org.example.smart_house_v1.entities.HouseSchedule;
import org.example.smart_house_v1.repository.HouseScheduleRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class HouseScheduleService {

    private final HouseScheduleRepository scheduleRepository;
    private final HouseService houseService;

    public HouseScheduleService(HouseScheduleRepository scheduleRepository,
                                HouseService houseService) {
        this.scheduleRepository = scheduleRepository;
        this.houseService = houseService;
    }

    @Scheduled(cron = "0 * * * * *")
    public void runScheduler() {
        LocalTime now = LocalTime.now()
                .truncatedTo(ChronoUnit.MINUTES);

        executeSchedules(now);
    }

    public void executeSchedules(LocalTime now) {
        List<HouseSchedule> schedules =
                scheduleRepository.findByTimeAndEnabled(now, true);

        schedules.forEach(s -> houseService.setMode(s.getHouse().getId(), s.getMode()));
    }
}

