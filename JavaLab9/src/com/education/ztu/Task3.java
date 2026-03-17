package com.education.ztu;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class Task3 {

    public static void run() {
        System.out.println("\nЗавдання 3: Робота з Reflection API");

        Class<Employee> employeeClass1 = Employee.class;
        try {
            Class<?> employeeClass2 = Class.forName("com.education.ztu.Employee");
            Employee emp = new Employee();
            Class<?> employeeClass3 = emp.getClass();

            System.out.println("\n1. Отримання об'єкта Class трьома способами");
            System.out.println("Спосіб 1 (.class): " + employeeClass1.getName());
            System.out.println("Спосіб 2 (Class.forName): " + employeeClass2.getName());
            System.out.println("Спосіб 3 (obj.getClass): " + employeeClass3.getName());


            System.out.println("\n2. Виведення членів класу");

            System.out.println("\nКонструктори:");
            Constructor<?>[] constructors = employeeClass1.getDeclaredConstructors();
            for (Constructor<?> c : constructors) {
                System.out.printf("  - %s %s(%s)\n",
                        Modifier.toString(c.getModifiers()),
                        c.getName(),
                        Arrays.toString(c.getParameterTypes()).replaceAll("[\\[\\]]", ""));
            }

            System.out.println("\nПоля:");
            Field[] fields = employeeClass1.getDeclaredFields();
            for (Field f : fields) {
                System.out.printf("  - %s %s %s\n",
                        Modifier.toString(f.getModifiers()),
                        f.getType().getSimpleName(),
                        f.getName());
            }

            System.out.println("\nМетоди:");
            Method[] methods = employeeClass1.getDeclaredMethods();
            for (Method m : methods) {
                System.out.printf("  - %s %s %s(%s)\n",
                        Modifier.toString(m.getModifiers()),
                        m.getReturnType().getSimpleName(),
                        m.getName(),
                        Arrays.toString(m.getParameterTypes()).replaceAll("[\\[\\]]", ""));
            }


            System.out.println("\n3. Створення екземпляра та виклик методу");

            Constructor<Employee> constructorWithArgs = employeeClass1.getDeclaredConstructor(String.class, String.class, String.class, String.class, String.class, String.class);
            Employee newEmployee = constructorWithArgs.newInstance(
                    "Тестовий Співробітник",
                    "Tester",
                    "1998-12-01",
                    "Test Address",
                    "test@example.com",
                    "+380991112233");

            System.out.println("Створено екземпляр: " + newEmployee);

            Method publicMethod = employeeClass1.getDeclaredMethod("getContactInfo", String.class);
            String contactInfo = (String) publicMethod.invoke(newEmployee, "Контакт");
            System.out.println("Результат виклику public методу: " + contactInfo);


            Method privateMethod = employeeClass1.getDeclaredMethod("calculateAge", int.class);
            privateMethod.setAccessible(true);
            int age = (int) privateMethod.invoke(newEmployee, 2025);
            System.out.println("Результат виклику private методу: " + age + " років (приблизно)");



            System.out.println("\n4. Робота з приватним полем");

            Field privateField = employeeClass1.getDeclaredField("privateSecretKey");
            privateField.setAccessible(true);

            String initialValue = (String) privateField.get(newEmployee);
            System.out.println("Початкове значення privateSecretKey: " + initialValue);

            String newValue = "new_secure_value_456";
            privateField.set(newEmployee, newValue);

            String updatedValue = (String) privateField.get(newEmployee);
            System.out.println("Оновлене значення privateSecretKey: " + updatedValue);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}