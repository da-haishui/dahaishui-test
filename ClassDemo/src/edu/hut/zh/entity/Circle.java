package edu.hut.zh.entity;

public class Circle {
    private double radius;

    public Circle() {
    }

    public Circle(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("半径必须为正数");
        }

    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("半径必须为正数");
        }
    }

    public void getArea() {
        double area = Math.PI * radius * radius;
        System.out.println("圆的面积为" + area);
    }

    public void getPerimeter() {
        double perimeter = 2 * Math.PI * radius;
        System.out.println("圆的周长为" + perimeter);
    }
}
