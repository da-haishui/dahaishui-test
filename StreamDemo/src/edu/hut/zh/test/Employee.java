package edu.hut.zh.test;

import java.util.Objects;

public class Employee {

    //    创建一个案例
    private String name;
    private String department;
    private int age;
    private double salary;
    private int yearsOfService;
    private boolean isFullTime;

    public Employee(String name, String department, int age, double salary, int yearsOfService, boolean isFullTime) {
        this.name = name;
        this.department = department;
        this.age = age;
        this.salary = salary;
        this.yearsOfService = yearsOfService;
        this.isFullTime = isFullTime;
    }

    public Employee() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getYearsOfService() {
        return yearsOfService;
    }

    public void setYearsOfService(int yearsOfService) {
        this.yearsOfService = yearsOfService;
    }

    public boolean isFullTime() {
        return isFullTime;
    }

    public void setFullTime(boolean fullTime) {
        isFullTime = fullTime;
    }

    @Override
    public String toString() {
        return "员工信息:" +
                "员工姓名='" + name + '\'' +
                ", 员工部门='" + department + '\'' +
                ", 员工年龄=" + age +
                ", 员工工资=" + salary +
                ", 工作年限=" + yearsOfService +
                ", 是否全职=" + isFullTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return age == employee.age && Double.compare(salary, employee.salary) == 0 && yearsOfService == employee.yearsOfService && isFullTime == employee.isFullTime && Objects.equals(name, employee.name) && Objects.equals(department, employee.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, department, age, salary, yearsOfService, isFullTime);
    }
}
