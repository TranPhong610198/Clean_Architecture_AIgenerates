package com.sami.presentation.controller;

import com.sami.application.port.in.CreateRoomCommand;
import com.sami.application.port.in.CreateRoomUseCase;
import com.sami.application.port.in.GetRoomUseCase;
import com.sami.domain.Room;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/rooms")
@RequiredArgsConstructor
@Tag(name = "Room Management", description = "Endpoints for managing rooms")
public class RoomController {

    private final CreateRoomUseCase createRoomUseCase;
    private final GetRoomUseCase getRoomUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new room", description = "Creates a room with room number, area, and price")
    public RoomResponse createRoom(@Valid @RequestBody CreateRoomRequest request) {
        CreateRoomCommand command = CreateRoomCommand.builder()
                .roomNumber(request.roomNumber())
                .area(request.area())
                .price(request.price())
                .build();
        
        Room room = createRoomUseCase.createRoom(command);
        return RoomResponse.fromDomain(room);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get room by ID", description = "Retrieves a room's details by its UUID")
    public RoomResponse getRoom(@PathVariable UUID id) {
        Room room = getRoomUseCase.getRoom(id);
        return RoomResponse.fromDomain(room);
    }
}
