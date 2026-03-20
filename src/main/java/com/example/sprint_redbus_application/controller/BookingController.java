package com.example.sprint_redbus_application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.sprint_redbus_application.dto.request.BookingRequestDTO;
import com.example.sprint_redbus_application.dto.response.BookingResponseDTO;
import com.example.sprint_redbus_application.service.Booking.BookingServiceImplementation;

@RestController
@RequestMapping("/book")
public class BookingController {

    @Autowired
    BookingServiceImplementation bookingService;

    @PostMapping
    public ResponseEntity<BookingResponseDTO> addBooking(@RequestBody BookingRequestDTO bookingRequestDTO){
        return new ResponseEntity<>(bookingService.addBooking(bookingRequestDTO),HttpStatus.OK);
    }
    
    @DeleteMapping("/deletePax/{bookingId}")
    public ResponseEntity<String> deletePassenger(@PathVariable Integer bookingId, @RequestParam String paxName){
        return new ResponseEntity<>(bookingService.deletePassenger(bookingId, paxName),HttpStatus.OK);
    }

    @DeleteMapping("/cancel/{bookingId}")
    public ResponseEntity<String> deleteBooking(@PathVariable Integer bookingId){
        return new ResponseEntity<>(bookingService.deleteBooking(bookingId),HttpStatus.OK);
    }


}
