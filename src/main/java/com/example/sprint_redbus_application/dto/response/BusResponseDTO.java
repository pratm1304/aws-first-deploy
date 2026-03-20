package com.example.sprint_redbus_application.dto.response;

import lombok.Data;

@Data
public class BusResponseDTO {
    private String busName;
    private String busSource;
    private String busDestination;
    private Integer busTotalSeats;
    private Double busFare;
}
