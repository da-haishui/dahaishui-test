package edu.hut.zh.entity;

public class Employee {
    private String name;
    private int id;
    private double salary;

    public Employee() {
    }

    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        if (salary >= 2000) {
            this.salary = salary;
        } else {
            this.salary = 2000;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 2000) {
            this.salary = salary;
        } else {
            this.salary = 2000;
        }

    }
}
