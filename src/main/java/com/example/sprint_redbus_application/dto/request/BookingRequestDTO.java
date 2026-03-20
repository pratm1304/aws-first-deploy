package com.example.sprint_redbus_application.dto.request;

import java.util.List;

import lombok.Data;

@Data
public class BookingRequestDTO {
    private List<PassengerRequestDTO> paxList;
    private Integer busId;
}
