package com.rental.carrental.repository;

import com.rental.carrental.model.Car;
import com.rental.carrental.model.CarStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Integer> {
    List<Car> findByStatus(CarStatus status);
}
