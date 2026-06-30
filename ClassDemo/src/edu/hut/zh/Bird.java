package edu.hut.zh;

public class Bird extends Animal {
    private String sex;

    public Bird(String name, String color, int age, String type, String sex) {
        super(name, color, age, type);
        this.sex = sex;
//        传入五个参数,四个父类有的传回去,新增的则新加一个this.sex=sex
    }

    @Override
    public void eat() {
        System.out.println("bird eat");
    }

    @Override
    public void makeSound() {
        System.out.println("jijiji");
    }
}
