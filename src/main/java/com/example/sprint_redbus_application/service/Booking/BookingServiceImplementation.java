package com.example.sprint_redbus_application.service.Booking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.sprint_redbus_application.dto.request.BookingRequestDTO;
import com.example.sprint_redbus_application.dto.request.PassengerRequestDTO;
import com.example.sprint_redbus_application.dto.response.BookingResponseDTO;
import com.example.sprint_redbus_application.dto.response.PaxBookingResponseDTO;
import com.example.sprint_redbus_application.entity.Booking;
import com.example.sprint_redbus_application.entity.Bus;
import com.example.sprint_redbus_application.entity.Passenger;
import com.example.sprint_redbus_application.entity.User;
import com.example.sprint_redbus_application.enums.BookingStatus;
import com.example.sprint_redbus_application.enums.PassengerStatus;
import com.example.sprint_redbus_application.exception.InsufficientResourceException;
import com.example.sprint_redbus_application.exception.ResourceNotFoundException;
import com.example.sprint_redbus_application.repository.BookingRepository;
import com.example.sprint_redbus_application.repository.BusRepository;
import com.example.sprint_redbus_application.repository.PassengerRepository;
import com.example.sprint_redbus_application.repository.UserRepository;
import com.example.sprint_redbus_application.security.CustomUserDetails;

@Service
public class BookingServiceImplementation implements BookingService {

    @Autowired
    BookingRepository bookingDAO;

    @Autowired
    UserRepository userDAO;

    @Autowired
    PassengerRepository paxDAO;

    @Autowired
    BusRepository busDAO;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public BookingResponseDTO addBooking(BookingRequestDTO bookingRequestDTO) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();

        Booking booking = new Booking();

        // setting user
        User user = userDAO.findById(userDetails.getUser().getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("UserId invalid...User NOT Found"));
        booking.setUser(user);

        // fetch bus Id
        Integer busId = bookingRequestDTO.getBusId();
        Bus bus = busDAO.findById(busId)
                .orElseThrow(() -> new ResourceNotFoundException("Bus ID invalid...Bus NOT Found"));

        // fetch pax list
        List<PassengerRequestDTO> paxDTOList = bookingRequestDTO.getPaxList();

        if (paxDTOList.size() == 0) {
            throw new ResourceNotFoundException("Atleast 1 passenger required to book ticket...");
        } else {
            if (bookingRequestDTO.getPaxList().size() <= bus.getBusAvailableSeats()) {
                List<Passenger> bookPaxList = new ArrayList<>();

                for (PassengerRequestDTO pax : paxDTOList) {
                    // set passenger object
                    Passenger passenger = modelMapper.map(pax, Passenger.class);
                    passenger.setBus(bus);
                    passenger.setPaxStatus(PassengerStatus.CONFIRMED);

                    paxDAO.save(passenger);

                    bookPaxList.add(passenger);
                }

                booking.setPassengers(bookPaxList);
                booking.setBookingTime(LocalDateTime.now());
                booking.setBookingStatus(BookingStatus.CONFIRMED);

                // reduce no of available setas in that bus
                bus.setBusAvailableSeats(bus.getBusAvailableSeats() - bookPaxList.size());
                busDAO.save(bus);

                Booking savedBooking = bookingDAO.save(booking);

                // return bookingDTO
                BookingResponseDTO bookingResponseDTO = new BookingResponseDTO();
                bookingResponseDTO.setBookingId(savedBooking.getBookingId());
                bookingResponseDTO.setPaxList(
                        bookPaxList.stream().map(pax -> modelMapper.map(pax, PaxBookingResponseDTO.class)).toList());
                bookingResponseDTO.setBusId(bus.getBusId());
                bookingResponseDTO.setBusName(bus.getBusName());
                bookingResponseDTO.setBusSource(bus.getBusSource());
                bookingResponseDTO.setBusDestination(bus.getBusDestination());
                bookingResponseDTO.setTotalFare((bookPaxList.size() * bus.getBusFare()));
                bookingResponseDTO.setBookingStatus(savedBooking.getBookingStatus());
                return bookingResponseDTO;
            } else {
                Integer availableSeats = bus.getBusAvailableSeats();
                throw new InsufficientResourceException(
                        "Insufficient Seats...Only " + availableSeats + " seats are available...");
            }
        }

    }

    @Override
    public String deleteBooking(Integer bookingId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();

        Integer userId = userDetails.getUser().getUserId();

        User loggedUser = userDAO.findById(userId).get();

        if (loggedUser.getBookings().stream().map(booking -> booking.getBookingId()).toList().contains(bookingId)) {
            Booking booking = bookingDAO.findById(bookingId).get();
            if (booking.getBookingStatus() == null) {
                booking.setBookingStatus(BookingStatus.CONFIRMED);
            }
            if (!booking.getBookingStatus().equals(BookingStatus.CANCELLED)) {
                booking.setBookingStatus(BookingStatus.CANCELLED);

                Bus bus = busDAO.findById(booking.getPassengers().get(0).getBus().getBusId()).get();
                bus.setBusAvailableSeats((bus.getBusAvailableSeats() + booking.getPassengers().size()));
                busDAO.save(bus);

                for(Passenger pax : booking.getPassengers()){
                    pax.setPaxStatus(PassengerStatus.CANCELLED);
                }

                bookingDAO.save(booking);

                

                return "Ticket cancelled successfully!";
            } else {
                return "Booking was already cancelled successfully!";
            }

        } else {

            return "Booking ID invalid...";

        }

    }

    @Override
    public String deletePassenger(Integer bookingId, String paxName) {

        // check if booking id is valid
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();

        Integer loggedUserId = userDetails.getUser().getUserId();

        User loggedInUser = userDAO.findById(loggedUserId).get();

        if (loggedInUser.getBookings().stream().map(booking -> booking.getBookingId()).toList().contains(bookingId)) {
            // check if pax exists
            Booking booking = bookingDAO.findById(bookingId).get();
            // check if booking is confirmed or cancelled
            if (booking.getBookingStatus().equals(BookingStatus.CONFIRMED)) {
                if (booking.getPassengers().stream().map(pax -> pax.getPaxName()).toList().contains(paxName)) {
                    Passenger pax = booking.getPassengers().stream().filter(paxx -> paxx.getPaxName().equals(paxName))
                            .findFirst().orElseThrow(() -> new ResourceNotFoundException("Passenger Not found"));
                    ;
                    pax.setPaxStatus(PassengerStatus.CANCELLED);
                    paxDAO.save(pax);
                }
            } else {
                throw new ResourceNotFoundException("Booking is already CANCELLED...");
            }

        } else {
            throw new ResourceNotFoundException("Booking ID is invalid...");
        }
        return "Passenger deleted successfully!";
    }

}
