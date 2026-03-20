package com.example.sprint_redbus_application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sprint_redbus_application.dto.request.UserRequestDTO;
import com.example.sprint_redbus_application.dto.response.BookingResponseDTO;
import com.example.sprint_redbus_application.dto.response.UserResponseDTO;
import com.example.sprint_redbus_application.service.User.UserServiceImplementation;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserServiceImplementation userService;

    @PostMapping("/add")
    public ResponseEntity<UserResponseDTO> addUser(@RequestBody UserRequestDTO userRequestDTO){
        return new ResponseEntity<>(userService.addUser(userRequestDTO),HttpStatus.OK);
    }

    @GetMapping("/viewBookings")
    public ResponseEntity<List<BookingResponseDTO>> viewBookings(){
        return new ResponseEntity<>(userService.viewAllBookings(),HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserResponseDTO>> allUsers(){
        return new ResponseEntity<>(userService.getAllUsers(),HttpStatus.OK);
    }

    @GetMapping("/delete/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer userId){
        return new ResponseEntity<>(userService.deleteUser(userId),HttpStatus.OK);
    }


}
