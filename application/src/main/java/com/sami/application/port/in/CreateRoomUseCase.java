package com.sami.application.port.in;

import com.sami.domain.Room;

public interface CreateRoomUseCase {
    Room createRoom(CreateRoomCommand command);
}
