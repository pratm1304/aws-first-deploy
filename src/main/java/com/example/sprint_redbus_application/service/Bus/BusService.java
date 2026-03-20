package com.example.sprint_redbus_application.service.Bus;

import java.util.List;

import com.example.sprint_redbus_application.dto.request.BusRequestDTO;
import com.example.sprint_redbus_application.dto.response.BusResponseDTO;
import com.example.sprint_redbus_application.dto.response.SearchBusesResponseDTO;

public interface BusService {

    public BusResponseDTO addBus(BusRequestDTO busDTO);

    public List<SearchBusesResponseDTO> SearchBuses(String source, String destination);

    public List<BusResponseDTO> viewAllBuses();

    public String deleteBus(Integer busId);

    public BusResponseDTO updateBus(Integer busId, BusRequestDTO busDTO);
    
}
