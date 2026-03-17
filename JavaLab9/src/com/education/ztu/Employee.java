package com.education.ztu;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface EmployeeInfo {
    String department() default "Unknown";
    String manager() default "N/A";
}

public class Employee {

    @EmployeeInfo(department = "IT", manager = "Ivanenko I.I.")
    private String privateSecretKey = "super_secure_key_123";

    public String fullName;
    public String position;

    private String birthDate;
    private String address;
    private String email;
    private String phoneNumber;

    public Employee() {
        System.out.println("Конструктор без аргументів викликано.");
    }

    public Employee(String fullName, String position, String birthDate, String address, String email, String phoneNumber) {
        this.fullName = fullName;
        this.position = position;
        this.birthDate = birthDate;
        this.address = address;
        this.email = email;
        this.phoneNumber = phoneNumber;
        System.out.println("Конструктор з аргументами викликано: " + fullName);
    }

    public String getContactInfo(String prefix) {
        return prefix + ": Email - " + email + ", Phone - " + phoneNumber;
    }

    private int calculateAge(int currentYear) {
        return currentYear - 1990;
    }

    public String getBirthDate() {
        return birthDate;
    }

    @Override
    public String toString() {
        return String.format("ПІБ: %-20s | Посада: %-15s | Дата нар.: %-10s | Адреса: %-20s | Email: %-25s | Тел: %s",
                fullName, position, birthDate, address, email, phoneNumber);
    }
}