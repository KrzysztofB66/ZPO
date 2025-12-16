package org.example.smart_house_v1.entities;

import jakarta.persistence.Entity;

@Entity
public class TV extends Device{

  @Override
  public void applyCommand(String command) {
  }
}
