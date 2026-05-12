package com.sami.application.port.in;

import com.sami.domain.Room;
import java.util.UUID;

public interface GetRoomUseCase {
    Room getRoom(UUID id);
}
