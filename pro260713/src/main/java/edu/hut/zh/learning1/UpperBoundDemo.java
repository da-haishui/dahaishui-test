package edu.hut.zh.learning1;

import java.util.ArrayList;
import java.util.List;

abstract class Animal {
    public abstract void eat();
}

class Dog extends Animal {

    @Override
    public void eat() {
        System.out.println("狗吃");
    }

    public void sleep() {
        System.out.println("狗睡觉");
    }
}

class Cat extends Animal {
    @Override
    public void eat() {
        System.out.println("猫吃");
    }
}

public class UpperBoundDemo {

    public static void addAll(List<? super Animal> animals) {
        animals.add(new Dog());
        animals.add(new Cat());
    }

    public static void main(String[] args) {

//        List list = new ArrayList<>();
//        list.add(new Dog());
//        list.add(new Cat());
//        UpperBoundDemo upperBoundDemo = new UpperBoundDemo();
//        upperBoundDemo.printAll(list);
//        printAll(list);
        List list = new ArrayList();
        addAll(list);
        System.out.println(list);
        printAll(list);
        System.out.println(list.getClass());
    }

    public static void printAll(List<? extends Animal> animals) {
        for (Animal animal : animals) {
            animal.eat();
        }
    }
}
