package com.sami.application.service;

import com.sami.application.port.in.CreateRoomCommand;
import com.sami.application.port.out.RoomRepository;
import com.sami.domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoomServiceTest {

    @Mock
    private RoomRepository roomRepository;

    private RoomService roomService;

    @BeforeEach
    void setUp() {
        roomService = new RoomService(roomRepository);
    }

    @Test
    void createRoom_Success() {
        // Arrange
        CreateRoomCommand command = CreateRoomCommand.builder()
                .roomNumber("101")
                .area(25.5)
                .price(new BigDecimal("1500.00"))
                .build();

        // When repository saves, just return the passed argument
        when(roomRepository.save(any(Room.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Room result = roomService.createRoom(command);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals("101", result.getRoomNumber());
        assertEquals(25.5, result.getArea().getValue());
        assertEquals(new BigDecimal("1500.00"), result.getPrice().getAmount());

        // Verify that the repository's save method was called once
        ArgumentCaptor<Room> roomCaptor = ArgumentCaptor.forClass(Room.class);
        verify(roomRepository, times(1)).save(roomCaptor.capture());
        
        Room savedRoom = roomCaptor.getValue();
        assertEquals("101", savedRoom.getRoomNumber());
    }

    @Test
    void createRoom_Failure_InvalidArea() {
        // Arrange
        CreateRoomCommand command = CreateRoomCommand.builder()
                .roomNumber("102")
                .area(-5.0) // Invalid area
                .price(new BigDecimal("1500.00"))
                .build();

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, 
                () -> roomService.createRoom(command)
        );
        assertEquals("Area must be greater than zero", exception.getMessage());

        // Verify repository was never called
        verify(roomRepository, never()).save(any(Room.class));
    }
    
    @Test
    void createRoom_Failure_EmptyRoomNumber() {
        // Arrange
        CreateRoomCommand command = CreateRoomCommand.builder()
                .roomNumber("   ") // Invalid room number
                .area(20.0) 
                .price(new BigDecimal("1500.00"))
                .build();

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, 
                () -> roomService.createRoom(command)
        );
        assertEquals("Room number cannot be empty", exception.getMessage());

        // Verify repository was never called
        verify(roomRepository, never()).save(any(Room.class));
    }
}
