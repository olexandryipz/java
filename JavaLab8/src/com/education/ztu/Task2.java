package com.education.ztu;

public class Task2 {
    public static void printItem(Printable printable) {
        printable.print();
    }

    public static void main(String[] args) {
        Printable myPrintable = () -> System.out.println("Це лямбда-вираз, який реалізує метод void print() інтерфейсу Printable.");

        myPrintable.print();

        System.out.println("\nПриклад використання в методі");
        printItem(() -> System.out.println("Цей лямбда-вираз передано як аргумент."));
    }
}