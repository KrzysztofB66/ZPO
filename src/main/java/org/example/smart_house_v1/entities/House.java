package org.example.smart_house_v1.entities;


import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Entity
public class House {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column
  private String name;

  @ManyToOne
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @OneToMany(mappedBy = "house", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<Room> rooms = new HashSet<>();

  @Enumerated(EnumType.STRING)
  private HouseMode mode;


  public void addRoom(Room room) {
    rooms.add(room);
    room.setHouse(this);
  }

  public Set<Room> removeRoom(Room room) {
    if(!rooms.contains(room)){
      return rooms;
    }
    rooms.remove(room);
    return rooms;
  }

  public House() {
  }

  public House(String name, User user) {
    this.name = name;
    this.user = user;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof House house)) return false;
    return id != null && id.equals(house.getId());
  }

  @Override
  public int hashCode() {
    return id != null ? id.hashCode() : 0;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public void nightMode() {
    rooms.forEach(Room::turnOffAllDevices);
  }

  public void setMode(HouseMode mode) {
    this.mode = mode;

    List<Device> allDevices = rooms.stream()
            .flatMap(room -> room.getDevices().stream())
            .toList();

    allDevices.forEach(device -> device.applyMode(mode));
  }

}
