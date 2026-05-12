package com.sami.presentation.controller;

import com.sami.domain.Room;
import java.math.BigDecimal;
import java.util.UUID;

public record RoomResponse(UUID id, String roomNumber, double area, BigDecimal price) {
    public static RoomResponse fromDomain(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getRoomNumber(),
                room.getArea().getValue(),
                room.getPrice().getAmount()
        );
    }
}
