package com.education.ztu;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;

public class Task5 {

    public static void practiceDateMethods() {
        LocalDateTime labStartTime = LocalDateTime.of(2025, Month.DECEMBER, 4, 9, 30, 0);

        System.out.println("1. Об'єкт та виведення компонентів");
        System.out.println("Час початку лабораторної: " + labStartTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")));

        DayOfWeek dayOfWeek = labStartTime.getDayOfWeek();
        int dayOfYear = labStartTime.getDayOfYear();
        int monthValue = labStartTime.getMonthValue();
        int year = labStartTime.getYear();
        int hour = labStartTime.getHour();
        int minute = labStartTime.getMinute();
        int second = labStartTime.getSecond();

        System.out.println("День тижня (Day of Week): " + dayOfWeek);
        System.out.println("День у році (Day of Year): " + dayOfYear);
        System.out.println("Місяць (Month): " + monthValue);
        System.out.println("Рік (Year): " + year);
        System.out.println("Години (Hour): " + hour);
        System.out.println("Хвилини (Minute): " + minute);
        System.out.println("Секунди (Second): " + second);

        System.out.println("\n2. Перевірка на високосний рік");
        boolean isLeap = labStartTime.toLocalDate().isLeapYear();
        System.out.println("Рік " + year + " високосний? " + isLeap);

        System.out.println("\n3. Порівняння з поточним часом");
        LocalDateTime currentTime = LocalDateTime.now();
        System.out.println("Поточний час: " + currentTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")));

        boolean isCurrentAfterStart = currentTime.isAfter(labStartTime);
        boolean isCurrentBeforeStart = currentTime.isBefore(labStartTime);

        System.out.println("Поточний час пізніший за початок лаби? (isAfter): " + isCurrentAfterStart);
        System.out.println("Поточний час раніший за початок лаби? (isBefore): " + isCurrentBeforeStart);

        System.out.println("\n4. Зміна елементів дати");

        LocalDateTime datePlusMonths = labStartTime.plusMonths(3);
        System.out.println("Дата + 3 місяці: " + datePlusMonths.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")));

        LocalDateTime dateWithDay = labStartTime.withDayOfMonth(20);
        System.out.println("Змінено день на 20: " + dateWithDay.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")));

        LocalDateTime dateWithTime = labStartTime.with(LocalTime.of(14, 0, 0));
        System.out.println("Змінено час на 14:00: " + dateWithTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")));

        LocalDate nextTuesday = labStartTime.toLocalDate().with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
        System.out.println("Наступний вівторок: " + nextTuesday.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")));
    }

    public static void main(String[] args) {
        practiceDateMethods();
    }
}