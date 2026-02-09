/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streams.AdvancedOperations;

import com.mycompany.streams.Employee;
import com.mycompany.streams.StaticUse;
import com.mycompany.streams.Student;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 *
 * @author bekoa
 */
public class AdvancedOperationsMain {
    public static void main(String[] args) {
        //Sort a list of employees by salary then by name.
        List<Employee> sortedEmployees = Employee.employees.stream()
                .sorted(Comparator
                        .comparing(Employee::getSalary)
                        .thenComparing(Employee::getName).reversed())
                .collect(Collectors.toList());
        System.out.println(sortedEmployees);
        System.out.println("----------------------------------------");
        //Find the second highest number in a list.
        Integer secondHighestNumber =StaticUse.numbers.stream()
                .distinct().sorted(Comparator.reverseOrder())
                .skip(1).findFirst().get();
        System.out.println(secondHighestNumber);
        System.out.println("----------------------------------------");
        //Find duplicate elements in a list of integers.
        Set<Integer> seen = new HashSet<>();

        Set<Integer> duplicates = StaticUse.numbers.stream()
        .filter(n -> !seen.add(n))
        .collect(Collectors.toSet());
        
        System.out.println(duplicates);
        System.out.println("----------------------------------------");
        //Remove null or empty strings from a list using stream.
        List<String> notNullStrings = StaticUse.names.stream()
                .filter(name -> name!=null&&name!="")
                .collect(Collectors.toList());
        System.out.println(notNullStrings);
        System.out.println("----------------------------------------");
        //Partition students into pass/fail groups based on grade.
        // say that the pass from 60 grade
        Map<Boolean, List<Student>> result =Student.students.stream()
                .collect(Collectors.partitioningBy(passOrNot -> passOrNot.getGrade() >= 60));
        System.out.println(result);

    }
}
