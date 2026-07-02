package edu.hut.zh;

public class Student {
    private String name;
    private int age;

    public Student() {
    }  // 必须有无参构造

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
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

    public void study(String subject) {
        System.out.println(name + " 正在学习 " + subject);
    }

    private void secretMethod() {
        System.out.println("这是一个私有方法");
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}