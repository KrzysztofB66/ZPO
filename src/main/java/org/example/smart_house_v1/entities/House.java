package org.example.smart_house_v1.entities;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.HashSet;
import java.util.Set;

@Entity
public class House {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column
  private String name;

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

  public void nightMode() {
    rooms.forEach(Room::turnOffAllDevices);
  }


}
