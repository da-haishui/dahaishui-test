package edu.hut.zh.gra;

public class Rect extends Shape {
    public int x;
    public int y;

    public Rect() {
    }

    public Rect(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public double getPerimeter() {
//        System.out.println("该矩形的周长为:" + (2 * x + 2 * y));
        return 2 * x + 2 * y;
    }

    @Override
    public double getArea() {
//        System.out.println("该矩形的面积是:" + (x * y));
        return x * y;
    }
}
