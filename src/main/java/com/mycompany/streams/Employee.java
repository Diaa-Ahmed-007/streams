/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streams;

import java.util.Arrays;
import java.util.List;

/**
 *
 * @author bekoa
 */
public class Employee {
    String name;
    int age;
    String department;
    double salary;

    // Constructor + Getters
    Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    
    
   public static List<Employee> employees = Arrays.asList(
    new Employee("Ali", 30, "HR", 5000),
    new Employee("Mona", 25, "IT", 7000),
    new Employee("Ahmed", 30, "HR", 5500),
    new Employee("Sara", 27, "IT", 7200),
    new Employee("Omar", 40, "Finance", 8000),
    new Employee("Laila", 35, "Finance", 8200)
);

    @Override
    public String toString() {
        return "Employee{" + "name=" + name + ", age=" + age + ", department=" + department + ", salary=" + salary + '}';
    }
   
   
}

