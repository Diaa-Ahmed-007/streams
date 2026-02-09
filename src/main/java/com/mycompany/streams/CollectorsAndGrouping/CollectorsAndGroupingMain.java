/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streams.CollectorsAndGrouping;

import com.mycompany.streams.Employee;
import static com.mycompany.streams.Employee.employees;
import com.mycompany.streams.StaticUse;
import com.mycompany.streams.Student;
import static com.mycompany.streams.Student.students;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 *
 * @author bekoa
 */
public class CollectorsAndGroupingMain {
    public static void main(String[] args) {
        //Group a list of students by their department.
        Map<String, List<Student>> groubByDepartment =students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment));
        System.out.println(groubByDepartment);
        System.out.println("-------------------------------------------------");
        //Partition a list of numbers into even and odd using partitioningBy.
        Map<Boolean, List<Integer>> splitIntoEvensAndOdds = StaticUse.numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(splitIntoEvensAndOdds);
        System.out.println("-------------------------------------------------");
        //Create a comma-separated string from a list of strings.
        String comma = StaticUse.names.stream().filter(n -> n!=null&&n!="").collect(Collectors.joining(" , "));
        System.out.println(comma);
        System.out.println("-------------------------------------------------");
        //Group employees by age and count how many per age.
         Map<Integer , Long> groupEmployeesByAge = Employee.employees.stream()
                 .collect(Collectors.groupingBy(Employee::getAge,Collectors.counting()
                 ));
         System.out.println(groupEmployeesByAge);
         System.out.println("-------------------------------------------------");
        //Find the average salary per department in a list of employees.
        Map<String,Double> avgSalary = Employee.employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment
                ,Collectors.averagingDouble(Employee::getSalary)
                ));
        System.out.println(avgSalary);
         
    }
}
