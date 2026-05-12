package com.sami.application.port.out;

import com.sami.domain.Room;
import java.util.Optional;
import java.util.UUID;

public interface RoomRepository {
    Room save(Room room);
    Optional<Room> findById(UUID id);
}
