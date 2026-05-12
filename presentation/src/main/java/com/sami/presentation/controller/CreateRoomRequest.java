package com.sami.presentation.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record CreateRoomRequest(
    @NotBlank(message = "Số phòng không được để trống")
    String roomNumber, 
    
    @Positive(message = "Diện tích phải lớn hơn 0")
    double area, 
    
    @NotNull(message = "Giá không được để trống")
    @Positive(message = "Giá phải lớn hơn 0")
    BigDecimal price
) {}
