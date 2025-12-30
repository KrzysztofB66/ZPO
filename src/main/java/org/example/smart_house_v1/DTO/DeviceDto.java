package org.example.smart_house_v1.DTO;

public record DeviceDto(Long id, String name, String type, String state, Integer temperature, Integer brightness, Integer volume) {}

