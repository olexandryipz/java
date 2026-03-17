package com.education.ztu;

import java.util.function.Function;
import java.util.stream.Stream;

public class Task3d {
    public static void main(String[] args) {
        Function<String, Integer> productOfNumbers = input -> {
            if (input == null || input.trim().isEmpty()) {
                return 0;
            }

            return Stream.of(input.split("\\s+"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Integer::parseInt)
                    .reduce(1, (a, b) -> a * b);
        };

        String input1 = "1 2 3 4";
        String input2 = "5 10 2";
        String input3 = "10 0 5";

        System.out.println("Добуток чисел у \"" + input1 + "\": " + productOfNumbers.apply(input1));
        System.out.println("Добуток чисел у \"" + input2 + "\": " + productOfNumbers.apply(input2));
        System.out.println("Добуток чисел у \"" + input3 + "\": " + productOfNumbers.apply(input3));
    }
}