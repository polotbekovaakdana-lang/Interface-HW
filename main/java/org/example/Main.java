package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
//Person obj = new Student();
//obj.work();
//
//Person obj2 = new Teacher();
//obj2.work();

Employer manager = new Manager("Manager" , 300);
Employer programmer = new Programmer("Programmer" , 500);
manager.calculateSalary();
programmer.calculateSalary();
manager.displayInfo();
programmer.displayInfo();


    }
}
