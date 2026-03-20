package com.example.sprint_redbus_application.dto.response;

import com.example.sprint_redbus_application.enums.PassengerStatus;

import lombok.Data;

@Data
public class PaxBookingResponseDTO {
    private String paxName;
    private String paxAge;
    private String paxGender;
    private PassengerStatus paxStatus;
}
