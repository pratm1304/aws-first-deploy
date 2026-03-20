package com.example.sprint_redbus_application.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.sprint_redbus_application.entity.Passenger;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger,Integer>{

    public Optional<Passenger> findByPaxName(String paxName); 

}
