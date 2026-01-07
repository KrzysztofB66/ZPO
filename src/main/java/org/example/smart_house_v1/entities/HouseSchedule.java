package org.example.smart_house_v1.entities;

import jakarta.persistence.*;
import java.time.LocalTime;

@Entity
public class HouseSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalTime time;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HouseMode mode;

    @Column(nullable = false)
    private boolean enabled = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "house_id", nullable = false)
    private House house;

    protected HouseSchedule() {}

    public HouseSchedule(LocalTime time, HouseMode mode, House house) {
        this.time = time;
        this.mode = mode;
        this.house = house;
    }

    public LocalTime getTime() {
        return time;
    }

    public HouseMode getMode() {
        return mode;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public House getHouse() {
        return house;
    }
    public Long getId() {
        return id;
    }

}
