package com.example.sprint_redbus_application.dto.response;

import java.util.List;

import lombok.Data;

@Data
public class PassengerResponseDTO {
    private List<String> paxNames;
    private String busName;
    private String busSource;
    private String busDestination;
}
