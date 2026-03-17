package com.education.ztu;

import java.util.function.Consumer;

public class Task3b {
    public static void main(String[] args) {
        Consumer<String> timeFilter = s -> {
            if (!s.startsWith("8:30") && !s.endsWith("9:30")) {
                System.out.println("Вивід: " + s);
            } else {
                System.out.println("Проігноровано: " + s);
            }
        };

        timeFilter.accept("Зустріч починається о 8:30");
        timeFilter.accept("Робочий час");
        timeFilter.accept("Робота закінчилася о 9:30");
        timeFilter.accept("Проміжна подія");

        System.out.println("\nВикористання .andThen()");
        Consumer<String> simplePrinter = s -> System.out.println("Другий Consumer: " + s);
        Consumer<String> combinedConsumer = timeFilter.andThen(simplePrinter);

        combinedConsumer.accept("Це тестовий рядок");
        combinedConsumer.accept("8:30 початок");
    }
}