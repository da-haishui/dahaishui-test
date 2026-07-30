package edu.hut.zh.gra;

import java.awt.*;

public class Circle extends Shape {
    private double radius;

    public Circle() {
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double getPerimeter() {
        return 3.14 * radius * 2;
    }

    @Override
    public double getArea() {
        return 3.14 * radius * radius;
    }
}
