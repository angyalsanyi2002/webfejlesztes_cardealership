package com.local.cardealership.controller;

import com.local.cardealership.data.CarRepository;
import com.local.cardealership.data.ReservationRepository;
import com.local.cardealership.entity.Car;
import com.local.cardealership.entity.CarStatus;
import com.local.cardealership.entity.ReservationStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class HomeController {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @GetMapping("/")
    public String home(Model model) {
        List<Car> cars = carRepository.findAll();
        model.addAttribute("cars", cars);

        Map<Long, String> reservedBy = new HashMap<>();
        for (Car car : cars) {
            if (car.getStatus() == CarStatus.RESERVED) {
                reservationRepository.findByCarAndStatus(car, ReservationStatus.APPROVED)
                        .ifPresent(reservation -> reservedBy.put(car.getId(), reservation.getUser().getFullName()));
            }
        }
        model.addAttribute("reservedBy", reservedBy);

        return "index";
    }
}
