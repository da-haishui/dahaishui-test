package edu.hut.zh.entity;

public class Circle {
    private int radius;

    public Circle() {
    }

    public Circle(int radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("半径不能为负数");
        }
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("半径不能为负数");
        }
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }

    public void calArea() {
        double area = Math.PI * radius * radius;
        System.out.println("当前圆面积为:" + area);
    }

    public void calPerimeter() {
        double perimeter = 2 * Math.PI * radius;
        System.out.println("当前圆周长为:" + perimeter);
    }
}
