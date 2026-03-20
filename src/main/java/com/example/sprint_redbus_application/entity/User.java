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
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    private String userName;
    private String userEmail;
    private String userPassword;
    private String userRole;

    //ROLE_ADMIN or ROLE_USER //(Spring Security format)

    @OneToMany(mappedBy = "user")
    private List<Booking> bookings;


}
