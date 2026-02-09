/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streams.BasicStreamOperations;

import com.mycompany.streams.StaticUse;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author bekoa
 */
public class BasicStreamOperationsMain {
    
    public static void main(String[] args) {
        //Filter even numbers from a list of integers.
        List<Integer> numsInEven = StaticUse.numbers.stream()
                .filter((n)->n%2==0).collect(Collectors.toList());
        System.out.println(numsInEven);
        System.out.println("-------------------------------------------");
        //Find names starting with a specific letter from a list of strings.
        List<String> namesStartWithA=StaticUse.names.stream()
                .filter((n)->n!=null&&n!=""&&(n.charAt(0)=='a'||n.charAt(0)=='A'))
                .collect(Collectors.toList());
        System.out.println(namesStartWithA);
        System.out.println("-------------------------------------------");
        //Convert all strings to uppercase using stream.
        List<String> namesInUpperCase = StaticUse.names.stream()
                .filter(n->n!=null)
                .map(n->n.toUpperCase())
                .collect(Collectors.toList());
        System.out.println(namesInUpperCase);
        System.out.println("-------------------------------------------");
        //Sort a list of integers in descending order using streams.
        List<Integer>numInDescendingOrder = StaticUse.numbers.stream()
                .sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(numInDescendingOrder);
        System.out.println("-------------------------------------------");
        //Remove duplicate elements from a list using distinct().
        List<Integer> numRemoveDuplicate = StaticUse.numbers.stream()
                .distinct().collect(Collectors.toList());
        System.out.println(numRemoveDuplicate);
        
    }
}
