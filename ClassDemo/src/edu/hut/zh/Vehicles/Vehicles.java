package edu.hut.zh.Vehicles;

public class Vehicles {
    private String brand;
    private String color;

    public Vehicles() {
    }

    public Vehicles(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void run() {
        System.out.println("车已经启动");
    }

    public void showInfo() {
        System.out.print("商标:" + brand + ",颜色:" + color);
    }
}
