package com.education.ztu;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task2 {

    public static void run() {
        System.out.println("Завдання 2: Робота з регулярними виразами");

        String text = """
                Список співробітників компанії "TechInnovations":
                1. Петренко Іван Сергійович, 35 років, Java Developer, 1990-08-15, вул. Соборна 10, email: petrenko.is@corp.com, тел: +38(097)123-45-67.
                2. Коваленко Ольга Ігорівна, 28 років, Project Manager, 20.05.1995, м. Київ, пр. Перемоги 5, email: o.kovalenko@corp.com, тел: 099-987-65-43.
                3. Сидорова Ганна Петрівна, 42 роки, HR Specialist, 1983-11-01, Львів, вул. Героїв УПА 22, email: s.hanna@corp.com, тел: +38050-555-11-22.
                4. Мельник Віктор Андрійович, 30 років, QA Engineer, 2005.10.10, Дніпро, вул. Тиха 7, email: melnik.va@corp.com, тел: (063) 111 22 33.
                5. Іваненко Катерина Миколаївна, 22 роки, Intern Developer, 1999/03/25, Одеса, пл. Грецька 1, email: k.ivanenko@corp.com, тел: +38067-999-00-11.
                """;

        System.out.println("\n1. Початковий текст");
        System.out.println(text);

        System.out.println("\n2. Пошук номерів телефонів та email");

        Pattern emailPattern = Pattern.compile("email:\\s*([\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,})");
        Pattern phonePattern = Pattern.compile("тел:\\s*([\\+\\(]?\\d{2,4}[\\)]?[\\s\\-]?\\d{2,4}[\\s\\-]?\\d{2,4}[\\s\\-]?\\d{2,4}[\\s\\-]?\\d{2,4})");

        Matcher emailMatcher = emailPattern.matcher(text);
        System.out.println("Email-и:");
        while (emailMatcher.find()) {
            System.out.println("   - " + emailMatcher.group(1));
        }

        Matcher phoneMatcher = phonePattern.matcher(text);
        System.out.println("\nНомери телефонів:");
        while (phoneMatcher.find()) {
            System.out.println("   - " + phoneMatcher.group(1));
        }

        System.out.println("\n3. Зміна формату дати народження");

        String dateRegex = "(\\d{2})[\\.\\/\\-](\\d{2})[\\.\\/\\-](\\d{4})|(\\d{4})[\\.\\/\\-](\\d{2})[\\.\\/\\-](\\d{2})";
        Pattern dateChangePattern = Pattern.compile(dateRegex);
        Matcher dateChangeMatcher = dateChangePattern.matcher(text);

        StringBuffer modifiedTextBuffer = new StringBuffer();

        while (dateChangeMatcher.find()) {
            String replacement = "";
            if (dateChangeMatcher.group(1) != null) {
                replacement = dateChangeMatcher.group(3) + "-" + dateChangeMatcher.group(2) + "-" + dateChangeMatcher.group(1);
            } else if (dateChangeMatcher.group(4) != null) {
                replacement = dateChangeMatcher.group(4) + "-" + dateChangeMatcher.group(5) + "-" + dateChangeMatcher.group(6);
            }

            dateChangeMatcher.appendReplacement(modifiedTextBuffer, replacement);
        }

        dateChangeMatcher.appendTail(modifiedTextBuffer);
        String textWithChangedDates = modifiedTextBuffer.toString();

        System.out.println("Текст після зміни формату дати:");
        System.out.println(textWithChangedDates);


        System.out.println("\n4. Зміна посад");

        Pattern employeeDataPattern = Pattern.compile("(\\d+\\.\\s*([^,]+),\\s*\\d{2}\\s*роки?,\\s*)([^,]+)(\\s*,\\s*.+)");
        Matcher positionChangeMatcher = employeeDataPattern.matcher(textWithChangedDates);

        StringBuffer finalModifiedTextBuffer = new StringBuffer();
        int count = 0;

        while (positionChangeMatcher.find()) {
            String newPosition = positionChangeMatcher.group(3);

            if (count == 0) {
                newPosition = "Senior Java Developer";
            } else if (count == 1) {
                newPosition = "Head of Projects";
            }

            String replacement = positionChangeMatcher.group(1) + newPosition + positionChangeMatcher.group(4);
            positionChangeMatcher.appendReplacement(finalModifiedTextBuffer, replacement);

            count++;
        }

        positionChangeMatcher.appendTail(finalModifiedTextBuffer);

        System.out.println("Текст після зміни посад:");
        System.out.println(finalModifiedTextBuffer.toString());
    }
}