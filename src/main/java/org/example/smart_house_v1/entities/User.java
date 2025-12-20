package org.example.smart_house_v1.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "app_user")
@NoArgsConstructor
@Data
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String email;

  @Column
  private String name;

  @Column
  private String surname;

  @OneToMany
  private Set<House> houses = new HashSet<>();

  public User(String email, String name, String surname) {
    this.email = email;
    this.name = name;
    this.surname = surname;
  }

  public Set<House> addHouse(House house) {
    houses.add(house);
    return houses;
  }

  public Set<House> removeHouse(House house) {
    if(!houses.contains(house)) {
      return houses;
    }
    houses.remove(house);
    return houses;
  }

  public void nightMode() {
    houses.forEach(House::nightMode);
  }
}
