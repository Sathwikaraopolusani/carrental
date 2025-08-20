package com.rental.carrental.model;

import jakarta.persistence.*;

@Entity
@Table(name = "car")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String model;
    private long year;

    @Enumerated(EnumType.STRING)
    private CarStatus status;

    public Car() {}

    public Car(int id, String name, String model, long year, CarStatus status){
        this.id = id;
        this.name = name;
        this.model = model;
        this.year = year;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public long getYear() { return year; }
    public void setYear(long year) { this.year = year; }

    public CarStatus getStatus() { return status; }
    public void setStatus(CarStatus status) { this.status = status; }
}
