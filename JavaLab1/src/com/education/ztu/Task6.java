package com.education.ztu;

import java.util.Scanner;
import java.util.Arrays;

public class Task6 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = 0;

        while (n <= 0) {
            System.out.print("Введіть кількість елементів (n > 0) для масиву Фібоначчі: ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if (n <= 0) {
                    System.out.println("Кількість елементів має бути більше нуля. Спробуйте ще раз.");
                }
            } else {
                System.out.println("Некоректний ввід. Введіть ціле число.");
                scanner.next();
            }
        }

        int[] fibonacciArray = createFibonacciArray(n);

        int[] reversedFibonacciArray = createReversedArray(fibonacciArray);

        System.out.println("\nРезультати:");

        System.out.println("Прямий масив Фібоначчі (" + n + " елементів):");
        System.out.println(Arrays.toString(fibonacciArray));

        System.out.println("Зворотний масив Фібоначчі:");
        System.out.println(Arrays.toString(reversedFibonacciArray));

        scanner.close();
    }

    private static int[] createFibonacciArray(int n) {
        if (n <= 0) {
            return new int[0];
        }

        int[] fibArray = new int[n];

        if (n >= 1) {
            fibArray[0] = 1;
        }
        if (n >= 2) {
            fibArray[1] = 1;
        }

        for (int i = 2; i < n; i++) {
            long nextFib = (long)fibArray[i - 1] + fibArray[i - 2];

            if (nextFib > Integer.MAX_VALUE) {
                fibArray[i] = Integer.MAX_VALUE;
            } else {
                fibArray[i] = (int) nextFib;
            }
        }

        return fibArray;
    }

    private static int[] createReversedArray(int[] sourceArray) {
        int n = sourceArray.length;
        int[] reversedArray = new int[n];

        for (int i = 0; i < n; i++) {
            reversedArray[i] = sourceArray[n - 1 - i];
        }

        return reversedArray;
    }
}