package edu.hut.zh.Vehicles;

public class Truck extends Vehicles {
    private double weight;

    public Truck() {
    }

    public Truck(String brand, String color, double weight) {
        super(brand, color);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void showTruck() {
        showInfo();
        System.out.println(",载重:" + weight + "吨");
    }
}
