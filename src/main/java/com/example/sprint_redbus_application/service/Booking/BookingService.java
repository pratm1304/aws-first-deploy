package com.example.sprint_redbus_application.service.Booking;

import com.example.sprint_redbus_application.dto.request.BookingRequestDTO;
import com.example.sprint_redbus_application.dto.response.BookingResponseDTO;

public interface BookingService {
    
    public BookingResponseDTO addBooking(BookingRequestDTO bookingRequestDTO);

    public String deleteBooking(Integer bookingId);

    public String deletePassenger(Integer bookingId, String paxName);

}
