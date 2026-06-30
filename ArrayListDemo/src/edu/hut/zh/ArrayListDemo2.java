package edu.hut.zh;

import java.util.ArrayList;

public class ArrayListDemo2 {
    public static void main(String[] args) {
//        创建一个ArrayList对象,类型为自定义类Person
        ArrayList<Person> persons = new ArrayList<Person>();
        persons.add(new Person());
//        persons为ArrayList类,不能直接调用Person里面的方法,也不能直接传值,需要获取第一个对象(即为Person)
        persons.get(0).setName("aa");
        persons.get(0).setAge(11);
//        打印输出同理
        System.out.println(persons.get(0).getAge());
//添加新对象
        persons.add(new Person("bb", 10));
//        直接打印,等于调用 persons.toString()。
//        getClass().getName() + "@" + Integer.toHexString(hashCode())
//        需要重写toString方法,可以用编辑器自动重写
        System.out.println(persons);

    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Person() {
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

//    @Override
//    public String toString() {
//        return "Person name:" + name + ",Person age:" + age;
//    }


    @Override
    public String toString() {
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}