package com.example.sprint_redbus_application.dto.response;

import java.util.List;

import com.example.sprint_redbus_application.enums.BookingStatus;

import lombok.Data;

@Data
public class BookingResponseDTO {
    private Integer bookingId;
    private List<PaxBookingResponseDTO> paxList;
    private Integer busId;
    private String busName;
    private String busSource;
    private String busDestination;
    private Double totalFare;
    private BookingStatus bookingStatus;
}
