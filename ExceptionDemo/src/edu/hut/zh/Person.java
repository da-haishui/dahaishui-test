package edu.hut.zh;

class Person {
    String name;
    int age;

    public Person(String name, int age) throws AgeOutOfBoundsException {
        this.name = name;
        if (age < 0 || age > 120) {
            throw new AgeOutOfBoundsException("年龄越界");
        } else {
            this.age = age;
        }
    }
}