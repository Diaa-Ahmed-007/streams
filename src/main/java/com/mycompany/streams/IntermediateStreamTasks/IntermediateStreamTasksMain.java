/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streams.IntermediateStreamTasks;

import com.mycompany.streams.StaticUse;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 *
 * @author bekoa
 */
public class IntermediateStreamTasksMain {
    public static void main(String[] args) {
       //Count the number of strings longer than 5 characters.
       long countOfStringThatHasLongerThan5Characters = StaticUse.names.stream()
               .filter(n->n!=null&&n.length()>5).count();
        System.out.println(countOfStringThatHasLongerThan5Characters);
        System.out.println("----------------------------------------------");
        //Find the first element in a stream that matches a given condition.
        Optional<Integer> firstNum = StaticUse.numbers.stream()
                .filter(n->n<2).findFirst();
        System.out.println(firstNum);
        System.out.println("----------------------------------------------");
        //Check if any number is divisible by 5 in a list.
        boolean anyDivisibleBy5 = StaticUse.numbers.stream()
                .anyMatch(n->n%5==0);
        System.out.println(anyDivisibleBy5);
        System.out.println("----------------------------------------------");
        //Collect elements into a Set instead of a List.
        Set<Integer> numsInSet = StaticUse.numbers.stream().collect(Collectors.toSet());
        System.out.println(numsInSet);
        System.out.println("----------------------------------------------");
        //Skip the first 3 elements and return the rest.
        List<Integer> numsAfter3Elements = StaticUse.numbers.stream()
                .skip(3).collect(Collectors.toList());
        System.out.println(numsAfter3Elements);
        
    }
}
