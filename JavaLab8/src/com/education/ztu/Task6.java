package com.education.ztu;

import java.util.Arrays;
import java.util.OptionalDouble;
import java.util.Optional;

public class Task6 {

    public static Optional<Integer> findMax(int[] array) {
        if (array == null || array.length == 0) {
            return Optional.empty();
        }

        return Arrays.stream(array)
                .boxed()
                .max(Integer::compare);
    }

    public static void main(String[] args) {
        int[] data1 = {10, 5, 20, 8, 15};
        int[] data2 = {};

        Optional<Integer> max1 = findMax(data1);

        Integer result1 = max1.orElse(-1);
        System.out.println("Максимальне значення (data1, orElse(-1)): " + result1);

        max1.ifPresent(val -> System.out.println("Максимальне значення (data1, ifPresent): " + val));

        Optional<Integer> max2 = findMax(data2);

        String finalResult = max2.map(String::valueOf)
                .orElseGet(() -> "Числа відсутні");

        System.out.println("Максимальне значення (data2): " + finalResult);


        OptionalDouble average = Arrays.stream(data1).average();
        System.out.println("\nСереднє значення (data1): " + average.orElse(0.0));
    }
}