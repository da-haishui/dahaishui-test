package edu.hut.zh.entity;

public class User {
    public int age;
    private String name;

    public User() {
        System.out.println("User无参");
    }

    public User(String name) {
        System.out.println("user有参");
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    private void print() {
        System.out.println("print方法");
    }

    public void run() {
        System.out.println("run方法");
    }
}