package com.education.ztu;

import java.util.Scanner;

public class Task5 {

    public static int calculateSumOfDigits(int number) {
        int sum = 0;

        int currentNumber = Math.abs(number);

        while (currentNumber > 0) {
            int digit = currentNumber % 10;

            sum += digit;

            currentNumber /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть ціле позитивне число: ");

        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();

            if (number < 0) {
                System.out.println("Будь ласка, введіть позитивне число.");
            }

            int sumOfDigits = calculateSumOfDigits(number);

            System.out.println("\nРезультат:");
            System.out.println("Сума цифр числа " + number + " дорівнює: " + sumOfDigits);

        } else {
            System.out.println("Помилка: Ви ввели некоректне ціле число.");
        }

        scanner.close();
    }
}