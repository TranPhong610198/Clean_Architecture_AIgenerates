package com.sami.infrastructure.persistence.adapter;

import com.sami.application.port.out.RoomRepository;
import com.sami.domain.Area;
import com.sami.domain.Price;
import com.sami.domain.Room;
import com.sami.infrastructure.persistence.entity.RoomJpaEntity;
import com.sami.infrastructure.persistence.repository.SpringDataRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class RoomRepositoryImpl implements RoomRepository {

    private final SpringDataRoomRepository springDataRoomRepository;

    @Override
    public Room save(Room room) {
        RoomJpaEntity entity = RoomJpaEntity.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .area(room.getArea().getValue())
                .price(room.getPrice().getAmount())
                .build();
        
        RoomJpaEntity savedEntity = springDataRoomRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Room> findById(UUID id) {
        return springDataRoomRepository.findById(id).map(this::toDomain);
    }

    private Room toDomain(RoomJpaEntity entity) {
        return new Room(
                entity.getId(),
                entity.getRoomNumber(),
                new Area(entity.getArea()),
                new Price(entity.getPrice())
        );
    }
}
