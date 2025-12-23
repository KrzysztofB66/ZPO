package org.example.smart_house_v1.entities;


import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class House {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column
  private String name;

  @ManyToOne
  @JoinColumn(name = "user_id")
  private User user;

  @OneToMany
  private Set<Room> rooms = new HashSet<>();

  public Set<Room> addRoom(Room room) {
    rooms.add(room);
    return rooms;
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

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public void nightMode() {
    rooms.forEach(Room::turnOffAllDevices);
  }


}
