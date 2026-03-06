package org.example;

public class Programmer implements Employer{
    private double salary;
    private String name;

    public Programmer(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double calculateSalary(){
        return salary;
    }

    @Override
    public void displayInfo() {
     System.out.println("Name: " + name);
     System.out.println("Salary: " + salary);
    }
}
