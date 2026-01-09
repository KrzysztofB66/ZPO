package org.example.smart_house_v1.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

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

  @Column(nullable = false)
  private String password;

  @Column
  private String name;

  @Column
  private String surname;

  @ToString.Exclude
  @EqualsAndHashCode.Exclude
  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
  private Set<House> houses = new HashSet<>();

  public User(String email, String name, String surname) {
    this.email = email;
    this.name = name;
    this.surname = surname;
  }

  public void addHouse(House house) {
    houses.add(house);
    house.setUser(this);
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

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof User user)) return false;
    return id != null && id.equals(user.getId());
  }

  @Override
  public int hashCode() {
    return id != null ? id.hashCode() : 0;
  }

}
