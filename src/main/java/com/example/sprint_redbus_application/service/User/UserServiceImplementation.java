package com.example.sprint_redbus_application.service.User;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.sprint_redbus_application.dto.request.UserRequestDTO;
import com.example.sprint_redbus_application.dto.response.BookingResponseDTO;
import com.example.sprint_redbus_application.dto.response.PaxBookingResponseDTO;
import com.example.sprint_redbus_application.dto.response.UserResponseDTO;
import com.example.sprint_redbus_application.entity.Booking;
import com.example.sprint_redbus_application.entity.User;
import com.example.sprint_redbus_application.exception.ResourceNotFoundException;
import com.example.sprint_redbus_application.repository.UserRepository;
import com.example.sprint_redbus_application.security.CustomUserDetails;


@Service
public class UserServiceImplementation implements UserService {

    private final PasswordEncoder passwordEncoder;

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    UserRepository userDAO;

    UserServiceImplementation(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponseDTO addUser(UserRequestDTO userDTO) {

        List<String> userEmails = userDAO.findAll().stream().map(user -> user.getUserEmail()).toList();

        if (userEmails.contains(userDTO.getUserEmail())) {
            throw new ResourceNotFoundException("Duplicate User...");
        } else {
            User user = modelMapper.map(userDTO, User.class);
            user.setUserRole("ROLE_USER");
            user.setUserPassword(passwordEncoder.encode(user.getUserPassword()));
            User savedUser = userDAO.save(user);

            // return userDTO
            UserResponseDTO userResponseDTO = modelMapper.map(savedUser, UserResponseDTO.class);
            return userResponseDTO;
        }

    }

    @Override
    public String deleteUser(Integer userId) {
        userDAO.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User Not Found..."));
        userDAO.deleteById(userId);
        return "User deleted successfully";
    }

    @Override
    public List<BookingResponseDTO> viewAllBookings() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();

        User loggedInUser = userDetails.getUser();

        User user = userDAO.findById(loggedInUser.getUserId()).orElseThrow(() -> new ResourceNotFoundException("User NOT found..."));
        
        List<Booking> bookings = user.getBookings();

        List<BookingResponseDTO> returnResponseDTOs = new ArrayList<>();

        for (Booking booking : bookings) {
            BookingResponseDTO bookingResponseDTO = new BookingResponseDTO();
            bookingResponseDTO.setBookingId(booking.getBookingId());
            List<PaxBookingResponseDTO> passengerRequestDTOs = booking.getPassengers().stream()
                    .map(pax -> modelMapper.map(pax, PaxBookingResponseDTO.class)).toList();
            bookingResponseDTO.setPaxList(passengerRequestDTOs);
            bookingResponseDTO.setBusId(booking.getPassengers().get(0).getBus().getBusId());
            bookingResponseDTO.setBusName(booking.getPassengers().get(0).getBus().getBusName());
            bookingResponseDTO.setBusSource(booking.getPassengers().get(0).getBus().getBusSource());
            bookingResponseDTO.setBusDestination(booking.getPassengers().get(0).getBus().getBusDestination());
            bookingResponseDTO.setTotalFare((booking.getPassengers().size()*booking.getPassengers().get(0).getBus().getBusFare()));
            bookingResponseDTO.setBookingStatus(booking.getBookingStatus());
            returnResponseDTOs.add(bookingResponseDTO);
        }
        return returnResponseDTOs;

    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userDAO.findAll().stream().map(user -> modelMapper.map(user, UserResponseDTO.class)).toList();
    }

}
