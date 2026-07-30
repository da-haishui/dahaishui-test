package edu.hut.zh.Emp;

public class FullTimeEmployee extends Employee {
    public FullTimeEmployee() {
    }

    public FullTimeEmployee(String name, int id) {
        super(name, id);
    }

    @Override
    public void calcSalary() {
        System.out.println("该员工月薪为固定值10000元");
    }
}
