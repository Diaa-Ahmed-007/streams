/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streams.NumericStreamsAndReductions;

import com.mycompany.streams.StaticUse;
import com.mycompany.streams.Student;
import static com.mycompany.streams.Student.students;
import java.util.Optional;
import java.util.OptionalDouble;

/**
 *
 * @author bekoa
 */
public class NumericStreamsAndReductionsMain {
    public static void main(String[] args) {
        //Calculate the sum of a list of integers using reduce.
        int sum = StaticUse.numbers.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println("sum = "+sum);
        System.out.println("--------------------------------------");
        //Find the maximum and minimum value in a list.
        Optional<Integer> max = StaticUse.numbers.stream()
                .max(Integer::compare);
        Optional<Integer> min = StaticUse.numbers.stream()
                .min(Integer::compare);
        System.out.println("max : "+ max.get());
        System.out.println("min : "+min.get());
        System.out.println("--------------------------------------");
        //Calculate the average of a list of doubles.
        OptionalDouble avg = students.stream()
        .mapToDouble(Student::getGrade).average();
        System.out.println("average = "+avg.getAsDouble());
        System.out.println("--------------------------------------");
        //Multiply all integers in a list together using reduce.
        int multiplyIntegers = StaticUse.numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println("mul = "+multiplyIntegers);
        System.out.println("--------------------------------------");
        //Count how many numbers are positive in a list.
        long countOfPositiveNum = StaticUse.numbers.stream()
                .filter(n-> n >0).count();
        System.out.println("countOfPositiveNum = "+countOfPositiveNum);
        
    }
}
