package edu.hut.zh;

public class Cat extends Animal {
    public Cat(String name, String color, int age, String type) {
        super(name, color, age, type);
    }

    @Override
    public void eat() {
        System.out.println("cat eat");
    }
}
