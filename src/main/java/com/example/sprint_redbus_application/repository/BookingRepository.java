package com.example.sprint_redbus_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sprint_redbus_application.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Integer>{

}
