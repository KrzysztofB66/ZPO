package org.example.smart_house_v1.repository;

import org.example.smart_house_v1.entities.HouseSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalTime;
import java.util.List;

public interface HouseScheduleRepository
        extends JpaRepository<HouseSchedule, Long> {

    List<HouseSchedule> findByEnabledTrue();
    List<HouseSchedule> findByHouseId(Long houseId);
    List<HouseSchedule> findByTimeAndEnabled(LocalTime time, boolean enabled);
}
