package com.sami.domain;

import java.util.UUID;

public class Room {
    private UUID id;
    private String roomNumber;
    private Area area;
    private Price price;

    public Room(UUID id, String roomNumber, Area area, Price price) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Room number cannot be empty");
        }
        this.id = id;
        this.roomNumber = roomNumber;
        this.area = area;
        this.price = price;
    }

    public static Room create(String roomNumber, Area area, Price price) {
        return new Room(UUID.randomUUID(), roomNumber, area, price);
    }

    public UUID getId() {
        return id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public Area getArea() {
        return area;
    }

    public Price getPrice() {
        return price;
    }
}
