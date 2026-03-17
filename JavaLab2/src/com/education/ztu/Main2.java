package com.education.ztu;

import java.util.OptionalDouble;

public class Main2 {

    public static void main(String[] args) {
        System.out.println("Демонстрація класу Operation:");

        double sum = Operation.addition(10.5, 5, 2.2, 7.8);
        System.out.printf("Додавання (10.5, 5, 2.2, 7.8): %.2f%n", sum);
        System.out.printf("Додавання (порожній список): %.2f%n", Operation.addition());

        double diff = Operation.subtraction(50, 5, 10, 2.5);
        System.out.printf("Віднімання (50, 5, 10, 2.5): %.2f%n", diff);
        double diffSingle = Operation.subtraction(100);
        System.out.printf("Віднімання (100, без від'ємників): %.2f%n", diffSingle);

        double prod = Operation.multiplication(2, 3, 4.5);
        System.out.printf("Множення (2, 3, 4.5): %.2f%n", prod);
        System.out.printf("Множення (порожній список): %.2f%n", Operation.multiplication());


        double div = Operation.division(100, 2, 5);
        System.out.printf("Ділення (100, 2, 5): %.2f%n", div);
        double divByZero = Operation.division(10, 2, 0);
        System.out.printf("Ділення на нуль: %s%n", Double.isNaN(divByZero) ? "NaN" : divByZero);


        double avg = Operation.average(10, 20, 30, 40);
        System.out.printf("Середнє (10, 20, 30, 40): %.2f%n", avg);
        System.out.printf("Середнє (порожній список): %.2f%n", Operation.average());


        double[] data = {1.5, 8.2, 4.1, 9.9, 0.5};

        OptionalDouble max = Operation.maximum(data);
        max.ifPresentOrElse(
                m -> System.out.printf("Максимум у масиві: %.1f%n", m),
                () -> System.out.println("Максимум: Масив порожній.")
        );

        OptionalDouble min = Operation.minimum(data);
        min.ifPresentOrElse(
                m -> System.out.printf("Мінімум у масиві: %.1f%n", m),
                () -> System.out.println("Мінімум: Масив порожній.")
        );

        Operation.maximum().ifPresentOrElse(
                m -> System.out.printf("Максимум у порожньому: %.1f%n", m),
                () -> System.out.println("Максимум: Порожній varargs.")
        );

        System.out.println("Значення Enum Location:");

        for (Location loc : Location.values()) {
            System.out.println("Location: " + loc);
        }
    }
}