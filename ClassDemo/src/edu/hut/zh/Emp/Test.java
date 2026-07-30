package edu.hut.zh.Emp;

public class Test {
    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee("张三", 1);
        Employee e2 = new PartTimeEmployee("李四", 2, 50, 240);

        e1.calcSalary();
        e2.calcSalary();
    }
}
