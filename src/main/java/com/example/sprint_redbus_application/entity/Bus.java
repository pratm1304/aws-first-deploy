package com.example.sprint_redbus_application.entity;




import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;


@Entity
@Data
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer busId;

    private String busName;
    private String busSource;
    private String busDestination;
    private Integer busTotalSeats;
    private Integer busAvailableSeats;
    private Double busFare;

    @OneToMany(mappedBy = "bus")
    private List<Passenger> passengers;


}
