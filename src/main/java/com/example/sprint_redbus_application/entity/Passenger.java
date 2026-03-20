package com.example.sprint_redbus_application.entity;

import java.util.List;

import com.example.sprint_redbus_application.enums.PassengerStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Passenger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer paxId;
    
    private String paxName;
    private String paxAge;
    private String paxGender;
    private PassengerStatus paxStatus;

    @ManyToOne
    private Bus bus;

    @ManyToMany(mappedBy = "passengers")
    private List<Booking> bookings;

}
