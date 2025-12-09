package com.local.cardealership.controller;

import com.local.cardealership.data.CarRepository;
import com.local.cardealership.data.ReservationRepository;
import com.local.cardealership.data.UserRepository;
import com.local.cardealership.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReservationController {

    @Autowired private ReservationRepository reservationRepository;
    @Autowired private CarRepository carRepository;
    @Autowired private UserRepository userRepository;

    @PostMapping("/reservations/request")
    public String requestReservation(@RequestParam Long carId, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new IllegalArgumentException("Car not found"));

        if (car.getStatus() == CarStatus.AVAILABLE) {
            Reservation reservation = new Reservation();
            reservation.setUser(user);
            reservation.setCar(car);
            reservationRepository.save(reservation);
        }
        return "redirect:/";
    }

    @GetMapping("/reservations/manage")
    public String manageReservations(Model model) {
        model.addAttribute("reservations", reservationRepository.findAllWithDetails());
        return "reservation-manage";
    }

    @PostMapping("/reservations/approve")
    public String approveReservation(@RequestParam Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Reservation not found"));

        reservation.setStatus(ReservationStatus.APPROVED);
        Car car = reservation.getCar();
        car.setStatus(CarStatus.RESERVED);

        reservationRepository.save(reservation);
        carRepository.save(car);

        return "redirect:/reservations/manage";
    }

    @PostMapping("/reservations/reject")
    public String rejectReservation(@RequestParam Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Reservation not found"));
        reservation.setStatus(ReservationStatus.REJECTED);
        reservationRepository.save(reservation);
        return "redirect:/reservations/manage";
    }
}
