package com.rental.carrental.controller;

import com.rental.carrental.model.Car;
import com.rental.carrental.service.CarService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private CarService carservice;

    public CarController(CarService carService) {
        this.carservice = carService;
    }

    @GetMapping("/available")
    public List<Car> getAvaialaleCars(){
        return carservice.getAvailableCars();
    }
}
