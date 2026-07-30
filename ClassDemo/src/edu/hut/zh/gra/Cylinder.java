package edu.hut.zh.gra;

public class Cylinder extends Circle {
    private double height;

    public Cylinder() {
    }

    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }

    public double getVolume() {
        return height * getArea();
    }

    public void showVolume() {
        System.out.println("Volume is " + getVolume());
    }

    @Override
    public double getPerimeter() {
        return 0.0;
    }

    @Override
    public double getArea() {
        return super.getArea() * 2 + super.getPerimeter() * height;
    }
}
