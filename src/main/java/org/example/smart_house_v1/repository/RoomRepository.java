package org.example.smart_house_v1.repository;

import java.util.List;
import org.example.smart_house_v1.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
//  Room updateRoom(Room room);
//  void deleteRoom(Room room);
//  List<Room> getAllRooms();
}
