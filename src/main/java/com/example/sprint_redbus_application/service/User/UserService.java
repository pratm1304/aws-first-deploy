package com.example.sprint_redbus_application.service.User;

import java.util.List;

import com.example.sprint_redbus_application.dto.request.UserRequestDTO;
import com.example.sprint_redbus_application.dto.response.BookingResponseDTO;
import com.example.sprint_redbus_application.dto.response.UserResponseDTO;

public interface UserService {

    public UserResponseDTO addUser(UserRequestDTO userDTO);

    public String deleteUser(Integer userId);

    public List<BookingResponseDTO> viewAllBookings();

    public List<UserResponseDTO> getAllUsers();

}
