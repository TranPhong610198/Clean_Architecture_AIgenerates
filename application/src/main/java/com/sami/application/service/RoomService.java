package com.sami.application.service;

import com.sami.application.port.in.CreateRoomCommand;
import com.sami.application.port.in.CreateRoomUseCase;
import com.sami.application.port.in.GetRoomUseCase;
import com.sami.application.port.out.RoomRepository;
import com.sami.application.exception.RoomNotFoundException;
import com.sami.domain.Area;
import com.sami.domain.Price;
import com.sami.domain.Room;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class RoomService implements CreateRoomUseCase, GetRoomUseCase {

    private final RoomRepository roomRepository;

    @Override
    public Room createRoom(CreateRoomCommand command) {
        Room room = Room.create(
                command.getRoomNumber(),
                new Area(command.getArea()),
                new Price(command.getPrice())
        );
        return roomRepository.save(room);
    }

    @Override
    public Room getRoom(UUID id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFoundException(id));
    }
}
