package org.example;

public class Manager implements Employer {
   private String name;
   private double salary;
   private int experience;
   public Manager(String name, double salary) {
       this.name = name;
       this.salary = salary;
   }

    @Override
    public double calculateSalary() {
        return salary;
    }

    @Override
    public void displayInfo() {
System.out.println("Name: " + name);
System.out.println("Salary: " + salary);
    }
}
