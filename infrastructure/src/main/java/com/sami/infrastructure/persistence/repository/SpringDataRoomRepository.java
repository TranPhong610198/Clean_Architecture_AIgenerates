package com.sami.infrastructure.persistence.repository;

import com.sami.infrastructure.persistence.entity.RoomJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataRoomRepository extends JpaRepository<RoomJpaEntity, UUID> {
}
