package edu.hut.zh.gra;

public class Test {
    public static void main(String[] args) {

        Circle c = new Circle(2);
        c.getPerimeter();
        Cylinder cy = new Cylinder(2, 2);

        System.out.println(cy.getArea());
        System.out.println(cy.getPerimeter());
        System.out.println(cy.getVolume());

    }
}
