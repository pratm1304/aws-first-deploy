package com.example.sprint_redbus_application.service.Bus;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sprint_redbus_application.dto.request.BusRequestDTO;
import com.example.sprint_redbus_application.dto.response.BusResponseDTO;
import com.example.sprint_redbus_application.dto.response.SearchBusesResponseDTO;
import com.example.sprint_redbus_application.entity.Bus;
import com.example.sprint_redbus_application.exception.ResourceNotFoundException;
import com.example.sprint_redbus_application.repository.BusRepository;

@Service
public class BusServiceImplementation implements BusService{

    @Autowired
    BusRepository busDAO;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public BusResponseDTO addBus(BusRequestDTO busDTO){
        Bus bus = new Bus();
        bus = modelMapper.map(busDTO,Bus.class);
        bus.setBusAvailableSeats(busDTO.getBusTotalSeats());
        //save bus object
        Bus savedBus = busDAO.save(bus);

        BusResponseDTO busResponseDTO = modelMapper.map(savedBus,BusResponseDTO.class);
        return busResponseDTO;
    }

    @Override
    public List<SearchBusesResponseDTO> SearchBuses(String source, String destination) {
        List<Bus> searchBusesResponseDTOs = busDAO.findAll().stream()
                .filter(bus -> bus.getBusSource().equalsIgnoreCase(source) && bus.getBusDestination().equalsIgnoreCase(destination))
                .toList();

        if(searchBusesResponseDTOs.size()==0){
            throw new ResourceNotFoundException("Sorry! No Buses for this route...");
        }

        List<SearchBusesResponseDTO> returnBusList = new ArrayList<>();
        for(Bus bus : searchBusesResponseDTOs){
            returnBusList.add(modelMapper.map(bus, SearchBusesResponseDTO.class));
        }    
        
        return returnBusList;
        
        
    }

    @Override
    public List<BusResponseDTO> viewAllBuses() {
        return busDAO.findAll().stream().map(bus -> modelMapper.map(bus,BusResponseDTO.class)).toList();
    }

    @Override
    public String deleteBus(Integer busId) {
        busDAO.findById(busId).orElseThrow(() -> new ResourceNotFoundException("Bus NOT Found..."));
        busDAO.deleteById(busId);
        return "Bus deleted successfully";
        
        
    }

    @Override
    public BusResponseDTO updateBus(Integer busId, BusRequestDTO busDTO) {
        Bus updatedBus = busDAO.findById(busId).orElseThrow(() -> new ResourceNotFoundException("Bus NOT Found..."));
        updatedBus.setBusName(busDTO.getBusName());
        updatedBus.setBusSource(busDTO.getBusSource());
        updatedBus.setBusDestination(busDTO.getBusDestination());
        updatedBus.setBusFare(busDTO.getBusFare());
        updatedBus.setBusTotalSeats(busDTO.getBusTotalSeats());
        busDAO.save(updatedBus);
        return modelMapper.map(updatedBus,BusResponseDTO.class);
    }

}
