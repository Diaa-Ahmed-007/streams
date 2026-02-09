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
public class Student {
    String name;
    String department;
    double grade;

    // Constructor + Getters
    Student(String name, String department, double grade) {
        this.name = name;
        this.department = department;
        this.grade = grade;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getGrade() { return grade; }
    
    public static List<Student> students = Arrays.asList(new Student("Ali", "IT", 85),
    new Student("Mona", "CS", 92),
    new Student("Ahmed", "IT", 60),
    new Student("Sara", "CS", 70),
    new Student("Omar", "IS", 45),
    new Student("Laila", "IS", 78)
);

    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", department=" + department + ", grade=" + grade + '}';
    }
}
