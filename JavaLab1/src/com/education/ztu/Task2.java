package com.education.ztu;

import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введіть перше ціле число (a):");
        int numberA = scanner.nextInt();

        System.out.println("Введіть друге ціле число (b):");
        int numberB = scanner.nextInt();

        int sum = numberA + numberB;

        System.out.println("Сума a + b = " + sum);

        scanner.close();
    }
}