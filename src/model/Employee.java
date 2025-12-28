package model;

import interfaces.IStudy;
import interfaces.IWork;

public class Employee extends Human implements IWork, IStudy {

    private double salary;
    private String position;

    public Employee(int age, String name, String email, double salary, String position) {
        super(age, name, email);
        this.salary = salary;
        this.position = position;
    }

    @Override
    public String getStatus() {
        return "I am an employee";
    }

    @Override
    public void work() {
        System.out.println("Working as " + position);
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public void study() {
        System.out.println("Employee is studying");
    }

    @Override
    public String getStudentId() {
        return "No student ID";
    }
}

