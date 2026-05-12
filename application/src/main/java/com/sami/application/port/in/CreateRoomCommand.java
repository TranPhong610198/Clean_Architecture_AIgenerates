package com.sami.application.port.in;

import lombok.Builder;
import lombok.Getter;
import java.math.BigDecimal;

@Getter
@Builder
public class CreateRoomCommand {
    private final String roomNumber;
    private final double area;
    private final BigDecimal price;
}
