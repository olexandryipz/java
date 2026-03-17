package com.education.ztu;

import java.lang.reflect.Field;
import java.lang.annotation.Annotation;

public class Task4 {

    public static void run() {
        System.out.println("\nЗавдання 4: Створення власної анотації");

        Employee employee = new Employee("Анотація Тест", "Test Position", "2000-01-01", "Addr", "a@b.com", "123");

        System.out.println("\n1. Об'єкт, що містить анотацію");
        System.out.println("Клас: " + employee.getClass().getName());
        System.out.println("Поле, до якого застосовано анотацію: privateSecretKey (див. Employee.java)");


        System.out.println("\n2. Отримання даних анотації");

        try {
            Class<?> employeeClass = employee.getClass();

            Field annotatedField = employeeClass.getDeclaredField("privateSecretKey");

            System.out.println("Поле: " + annotatedField.getName());

            if (annotatedField.isAnnotationPresent(EmployeeInfo.class)) {
                EmployeeInfo info = annotatedField.getAnnotation(EmployeeInfo.class);

                System.out.println("\nЗнайдено анотацію @EmployeeInfo:");
                System.out.println("  - department: " + info.department());
                System.out.println("  - manager: " + info.manager());

            } else {
                System.out.println("Поле privateSecretKey не містить анотацію @EmployeeInfo.");
            }

            System.out.println("\nУсі анотації на полі " + annotatedField.getName() + ":");
            for (Annotation an : annotatedField.getAnnotations()) {
                System.out.println("  - " + an.annotationType().getName());
            }

        } catch (NoSuchFieldException e) {
            System.err.println("Поле не знайдено: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}