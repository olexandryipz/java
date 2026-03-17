package com.education.ztu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

class Message {
    private String text;
    public Message() { this.text = "Стандартне повідомлення"; }
    public Message(String text) { this.text = "Повідомлення: " + text; }
    public void printText() { System.out.println("Метод: " + text); }
    public static void printStatic(String s) { System.out.println("Статика: " + s.toUpperCase()); }
}

public class Task5 {
    public static void main(String[] args) {
        System.out.println("1. Посилання на статичний метод (Static Method Reference)");
        Consumer<String> staticPrinter = Message::printStatic;
        staticPrinter.accept("це статичний виклик");

        System.out.println("\n2. Посилання на метод екземпляра (Instance Method Reference)");
        Message msg = new Message("Привіт");
        Runnable instancePrinter = msg::printText;
        instancePrinter.run();

        System.out.println("\n3. Посилання на конструктор без аргументів (Constructor Reference)");
        Supplier<Message> messageSupplier = Message::new;
        messageSupplier.get().printText();

        System.out.println("\n4. Посилання на конструктор з аргументом (Constructor Reference)");
        Function<String, Message> messageCreator = Message::new;
        messageCreator.apply("Створено через функцію").printText();

        System.out.println("\n5. Посилання на метод певного об'єкта довільного типу (Arbitrary Object of a Particular Type Method Reference)");
        Function<List<?>, Integer> listSizeFunction = List::size;
        System.out.println("Розмір списку: " + listSizeFunction.apply(Arrays.asList(1, 2, 3)));
    }
}