package com.education.ztu;

public class Task2 {

    public static void practiceStringBuilderMethods(int num1, int num2) {

        System.out.println("1. Створення рядків за допомогою append()");

        StringBuilder sb1 = new StringBuilder();
        sb1.append(num1).append(" + ").append(num2).append(" = ").append(num1 + num2);
        System.out.println("Додавання: " + sb1.toString());

        StringBuilder sb2 = new StringBuilder();
        sb2.append(num1).append(" - ").append(num2).append(" = ").append(num1 - num2);
        System.out.println("Віднімання: " + sb2.toString());

        StringBuilder sb3 = new StringBuilder();
        sb3.append(num1).append(" * ").append(num2).append(" = ").append(num1 * num2);
        System.out.println("Множення:  " + sb3.toString());

        System.out.println("\n2. Модифікація рядка \"" + sb1 + "\"");

        StringBuilder sb4 = new StringBuilder(sb1.toString());
        int equalsIndex = sb4.indexOf("=");

        if (equalsIndex != -1) {
            sb4.insert(equalsIndex, " рівно ");

            int oldEqualsIndex = sb4.indexOf("=");
            if (oldEqualsIndex != -1) {
                sb4.deleteCharAt(oldEqualsIndex);
            }
        }
        System.out.println("Заміна '=' на 'рівно' (insert/delete): " + sb4.toString());

        StringBuilder sb5 = new StringBuilder(sb1.toString());
        int equalsIndexStart = sb5.indexOf("=");
        int equalsIndexEnd = equalsIndexStart + 1;

        if (equalsIndexStart != -1) {
            sb5.replace(equalsIndexStart, equalsIndexEnd, " рівно ");
        }
        System.out.println("Заміна '=' на 'рівно' (replace): " + sb5.toString());

        StringBuilder sb6 = new StringBuilder(sb1.toString());
        sb6.reverse();
        System.out.println("Реверсований рядок: " + sb6.toString());

        System.out.println("\n3. Довжина та Capacity (для рядка \"" + sb1 + "\")");
        System.out.println("Довжина (length): " + sb1.length());
        System.out.println("Ємність (capacity): " + sb1.capacity());

    }

    public static void main(String[] args) {
        int numA = 4;
        int numB = 36;
        practiceStringBuilderMethods(numA, numB);
    }
}