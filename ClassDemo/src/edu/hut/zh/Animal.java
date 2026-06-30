package edu.hut.zh;

public class Animal {

    //设计一个animal类,四个属性分别四种修饰符
    //设计子类Bird,新增一个属性,构造方法怎么改?
    //设计一个子类Cat,减少一个属性age,构造方法又怎么改?
    public String color;
    protected int age;
    String type;
    private String name;


    public Animal(String name, String color, int age, String type) {
        this.name = name;
        this.color = color;
        this.age = age;
        this.type = type;
    }


    public void eat() {
        System.out.println(name + "eat");
    }

    protected void sleep() {
        System.out.println(name + "sleep");
    }

    void showType() {
        System.out.println(name + "的类型是" + type);
    }

    private void breathe() {
        System.out.println(name + "breathe");
    }


    public void makeSound() {
        System.out.println("make ");
    }
}
