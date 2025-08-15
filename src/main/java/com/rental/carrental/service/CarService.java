package com.rental.carrental.service;

import com.rental.carrental.model.Car;
import com.rental.carrental.model.CarStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.rental.carrental.model.CarStatus.status.AVAILABLE;
import static com.rental.carrental.model.CarStatus.status.RENTED;

@Service
public class CarService {

    List<Car> cars= new ArrayList<Car>();

    public CarService(){
        cars.add(new Car(1,"toyota","Camey",2025, AVAILABLE));
        cars.add(new Car(2,"Honda","City",2023, RENTED));
        cars.add(new Car(3,"MG","Hector",2025, AVAILABLE));
    }
    public List<Car> getAvailableCars(){
        List<Car> car= new ArrayList<Car>();
        for(int i=0; i<cars.size();i++){
            if(cars.get(i).getStatus() == CarStatus.status.AVAILABLE){
                car.add(cars.get(i));
            }
        }
            return car;
    }

}
