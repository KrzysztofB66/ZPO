package org.example.smart_house_v1.entities;


import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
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
