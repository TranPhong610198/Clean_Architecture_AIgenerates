package com.sami.infrastructure.config;

import com.sami.application.port.out.RoomRepository;
import com.sami.application.service.RoomService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.sami.infrastructure.persistence.repository")
@EntityScan(basePackages = "com.sami.infrastructure.persistence.entity")
public class ApplicationConfig {

    @Bean
    public RoomService roomService(RoomRepository roomRepository) {
        return new RoomService(roomRepository);
    }
}
