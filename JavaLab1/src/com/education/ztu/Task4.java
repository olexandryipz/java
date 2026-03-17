package com.education.ztu;

import java.util.Scanner;

public class Task4 {

    public static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть перше ціле додатне число: ");
        int numberA = scanner.nextInt();

        System.out.print("Введіть друге ціле додатне число: ");
        int numberB = scanner.nextInt();

        if (numberA <= 0 || numberB <= 0) {
            System.out.println("Помилка: обидва числа мають бути додатними.");
            numberA = Math.abs(numberA);
            numberB = Math.abs(numberB);
        }

        int gcd = findGCD(numberA, numberB);

        System.out.println("\nРезультат:");
        System.out.println("Найбільший спільний дільник чисел " + numberA + " та " + numberB + " дорівнює: " + gcd);

        scanner.close();
    }
}