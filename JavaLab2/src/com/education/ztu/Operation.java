package com.education.ztu;

import java.util.Arrays;
import java.util.OptionalDouble;

public class Operation {

    public static double addition(double... numbers) {
        double result = 0;
        for (double num : numbers) {
            result += num;
        }
        return result;
    }

    public static double subtraction(double first, double... rest) {
        double result = first;
        for (double num : rest) {
            result -= num;
        }
        return result;
    }

    public static double multiplication(double... numbers) {
        if (numbers.length == 0) return 1.0;
        double result = 1;
        for (double num : numbers) {
            result *= num;
        }
        return result;
    }

    public static double division(double first, double... rest) {
        if (rest.length == 0) {
            System.err.println("Помилка: Недостатньо аргументів для ділення (потрібен хоча б один дільник).");
            return Double.NaN;
        }
        double result = first;
        for (double num : rest) {
            if (num == 0) {
                System.err.println("Помилка: Ділення на нуль.");
                return Double.NaN;
            }
            result /= num;
        }
        return result;
    }

    public static double average(double... numbers) {
        if (numbers.length == 0) return 0.0;
        return addition(numbers) / numbers.length;
    }

    public static OptionalDouble maximum(double... numbers) {
        if (numbers.length == 0) return OptionalDouble.empty();
        return Arrays.stream(numbers).max();
    }

    public static OptionalDouble minimum(double... numbers) {
        if (numbers.length == 0) return OptionalDouble.empty();
        return Arrays.stream(numbers).min();
    }
}