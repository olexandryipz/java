package com.education.ztu;

import java.util.function.Supplier;

public class Task3c {
    public static void main(String[] args) {
        Supplier<String> upperCaseSentenceSupplier = () -> {
            String sentence = "це речення генерується за допомогою supplier.";
            return sentence.toUpperCase();
        };

        String result = upperCaseSentenceSupplier.get();
        System.out.println("Згенероване речення: " + result);

        System.out.println("Згенероване речення (ще раз): " + upperCaseSentenceSupplier.get());
    }
}