package com.example.sprint_redbus_application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.sprint_redbus_application.dto.request.BusRequestDTO;
import com.example.sprint_redbus_application.dto.response.BusResponseDTO;
import com.example.sprint_redbus_application.dto.response.SearchBusesResponseDTO;
import com.example.sprint_redbus_application.service.Bus.BusServiceImplementation;

@RestController
@RequestMapping("/bus")
public class BusController {

    @Autowired
    BusServiceImplementation busService;

    @PostMapping("/add")
    public ResponseEntity<BusResponseDTO> addBus(@RequestBody BusRequestDTO busDTO){
        return new ResponseEntity<>(busService.addBus(busDTO),HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<SearchBusesResponseDTO>> SearchBuses(@RequestParam String source, @RequestParam String destination){
        return new ResponseEntity<>(busService.SearchBuses(source, destination),HttpStatus.OK);
    }

    @GetMapping("/viewAll")
    public ResponseEntity<List<BusResponseDTO>> viewAllBuses(){
        return new ResponseEntity<>(busService.viewAllBuses(),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{busId}")
    public ResponseEntity<String> deleteBus(@PathVariable Integer busId){
        return new ResponseEntity<>(busService.deleteBus(busId),HttpStatus.OK);
    }

    @PutMapping("/update/{busId}")
    public ResponseEntity<BusResponseDTO> deleteBus(@PathVariable Integer busId, @RequestBody BusRequestDTO busDTO){
        return new ResponseEntity<>(busService.updateBus(busId, busDTO),HttpStatus.OK);
    }

}
