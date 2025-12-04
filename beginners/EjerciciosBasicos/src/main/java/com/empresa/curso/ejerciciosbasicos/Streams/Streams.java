package com.empresa.curso.ejerciciosbasicos.Streams;

import java.util.ArrayList;
//import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streams {
    
    public static void main(String[] args) {
        /* 
        //Ejercicio de Streams 1
       List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Using a Stream to filter even numbers and then double them
        List<Integer> evenNumber = numbers.stream()
            .filter(n -> n % 2 == 0)   // Filter even numbers
            .toList(); // Collect the results into a new list

        System.out.println("Even Numbers List: " + evenNumber); // [2, 4, 6, 8, 10]
        */

        /* 
        //Ejercicio de Streams 2
        Stream<Integer> stream = Stream.of(1,2,3,4,5,6,7,8,9);
        stream.forEach(p -> System.out.println(p));
        */

        /* 
        //Ejercicio de Streams 3
        List<Integer> list = new ArrayList<Integer>();

        for(int i = 1; i< 10; i++){
            list.add(i);
        }

        Stream<Integer> stream = list.stream();
        stream.forEach(p -> System.out.println(p));
        */

        //Ejercicio de Streams 4
        List<Integer> list = new ArrayList<Integer>();
 
        for(int i = 1; i< 10; i++){
            list.add(i);
        }

        Stream<Integer> stream = list.stream();
        List<Integer> evenNumbersList = stream.filter(i -> i%2 == 0)
                                            .collect(Collectors.toList());
        //El collcetors nos permite modificar el resultado del stream si quisieramos
        System.out.print(evenNumbersList);
    }
}
