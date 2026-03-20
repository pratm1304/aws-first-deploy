package com.example.sprint_redbus_application.dto.response;

import lombok.Data;

@Data
public class SearchBusesResponseDTO {
    private String busName;
    private String busSource;
    private String busDestination;
    private Integer busAvailableSeats;
    private Double busFare;
}
