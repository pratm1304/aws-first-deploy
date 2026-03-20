package com.example.sprint_redbus_application.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.example.sprint_redbus_application.enums.BookingStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookingId;

    @Column(columnDefinition="Timestamp")
    private LocalDateTime bookingTime;

    private BookingStatus bookingStatus;

    @ManyToMany
    private List<Passenger> passengers;

    @ManyToOne
    private User user;

}
