package com.rental.carrental.model;



public class Car {

    int Id;
    String name;
    String model;
    long year;
    CarStatus.status status;

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public long getYear() {
        return year;
    }

    public void setYear(long year) {
        this.year = year;
    }

    public CarStatus.status getStatus() {
        return status;
    }

    public void setStatus(CarStatus.status status) {
        this.status = status;
    }



    public Car(int Id, String name, String model, long year, CarStatus.status status){
        this.Id=Id;
        this.name=name;
        this.model=model;
        this.year=year;
        this.status= status;
    }
}
