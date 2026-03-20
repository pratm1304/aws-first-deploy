package com.example.sprint_redbus_application.dto.request;

import lombok.Data;

@Data
public class BusRequestDTO {
    private String busName;
    private String busSource;
    private String busDestination;
    private Integer busTotalSeats;
    private Double busFare;
}
