package edu.hut.zh.Vehicles;

import java.io.Serializable;

public class Car extends Vehicles implements chargeable {
    private int seats;


    public Car() {
    }

    public Car(String brand, String color, int seats) {
        super(brand, color);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public void showCar() {
        showInfo();
        System.out.println(",座位: " + seats);
    }

    @Override
    public void charge() {
        System.out.println("可以充电");
    }
}
