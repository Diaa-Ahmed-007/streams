/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.streams.OptionalMapFlatMap;

import com.mycompany.streams.Employee;
import com.mycompany.streams.StaticUse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 *
 * @author bekoa
 */
public class OptionalMapFlatMapMain {
    public static void main(String[] args) {
        //Flatten a list of lists into a single list.
        
        List<String> flatList = StaticUse.nestedWords.stream()
        .flatMap(List::stream)
        .collect(Collectors.toList());

        System.out.println(flatList);
        
        List<List<String>> flatListPS = StaticUse.nestedWords;
        // another way with for loop just for problem solving practice
        List<String> sperateWords = new ArrayList<>();
        for (int i = 0; i < flatListPS.size(); i++) {
            List<String> everyList = flatListPS.get(i);
            for (int j = 0; j < everyList.size(); j++) {
                sperateWords.add(everyList.get(j));
            }
        }
        System.out.println("with for loop = "+ sperateWords);
        System.out.println("----------------------------------------------------");
        //Extract all unique characters from a list of words.
        List<String> words = Arrays.asList("Java", "Stream");

        Set<String> chars = words.stream()
        .flatMap(word -> Arrays.stream(word.split("")))
        .collect(Collectors.toSet());

        System.out.println(chars);
        System.out.println("----------------------------------------------------");
        //Filter a list of Optionals and collect non-empty values.
        List<Optional<String>> optionals = Arrays.asList(
        Optional.of("Ali"),
        Optional.empty(),
        Optional.of("Mona")
        );
        
        List<String> values = optionals.stream()
        .flatMap(Optional::stream)
        .collect(Collectors.toList());

        System.out.println(values);
        System.out.println("----------------------------------------------------");
        //Map a list of strings to their lengths.
        List<Integer> namesLengths = StaticUse.names.stream()
        .filter(name-> name!=null)
        .map(String::length)
        .collect(Collectors.toList());

        System.out.println(namesLengths);
        System.out.println("----------------------------------------------------");
        //Return a list of uppercased words that start with “A”.
        List<String> namesStartsWithA = StaticUse.names.stream()
                .filter(name-> name!=null&&name!=""&&name.charAt(0)=='A')
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(namesStartsWithA);
        
    }


}
