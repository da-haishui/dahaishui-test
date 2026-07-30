package edu.hut.zh.entity;

public class Rectangle {
    private double length;
    private double width;

    public Rectangle() {
    }

    public Rectangle(double length, double width) {
        if (length > 0 && width > 0) {
            this.length = length;
            this.width = width;
        }
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        }
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        }
    }

    public void getArea() {
        double area = length * width;
        System.out.println("该矩形面积为:" + area);
    }

    public void getPerimeter() {
        double perimeter = length + width;
        System.out.println("该矩形周长为:" + perimeter);
    }
}
