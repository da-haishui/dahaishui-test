package edu.hut.zh.Emp;

public class PartTimeEmployee extends Employee {
    private double salaryPerHour;
    private double workingHours;

    public PartTimeEmployee() {
    }

    public PartTimeEmployee(String name, int id, double workingHours, double salaryPerHour) {
        super(name, id);
        this.workingHours = workingHours;
        this.salaryPerHour = salaryPerHour;
    }

    public double getSalaryPerHour() {
        return salaryPerHour;
    }

    public void setSalaryPerHour(double salaryPerHour) {
        this.salaryPerHour = salaryPerHour;
    }

    public double getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(double workingHours) {
        this.workingHours = workingHours;
    }

    @Override
    public void calcSalary() {
        System.out.println("该员工时薪为:" + salaryPerHour + "该员工的工时为:" + workingHours);
        System.out.println("计算得该员工的月薪为:" + (salaryPerHour * workingHours));
    }
}
