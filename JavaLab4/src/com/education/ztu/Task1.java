package com.education.ztu;

public class Task1 {

    public static void practiceStringMethods(String inputString) {
        System.out.println("Вхідний рядок: \"" + inputString + "\"");

        char lastChar = inputString.charAt(inputString.length() - 1);
        System.out.println("1. Останній символ рядка: " + lastChar);

        boolean endsWithExclamations = inputString.endsWith("!!!");
        System.out.println("2. Чи закінчується рядок на \"!!!\": " + endsWithExclamations);

        boolean startsWithIlearn = inputString.startsWith("I learn ");
        System.out.println("3. Чи починається рядок на \"I learn \": " + startsWithIlearn);

        boolean containsJava = inputString.contains("Java");
        System.out.println("4. Чи містить рядок \"Java\": " + containsJava);

        int javaPosition = inputString.indexOf("Java");
        System.out.println("5. Позиція (індекс) підрядка \"Java\": " + javaPosition);

        String replacedString = inputString.replace('a', 'o');
        System.out.println("6. Рядок після заміни 'a' на 'o': \"" + replacedString + "\"");

        String upperCaseString = inputString.toUpperCase();
        System.out.println("7. Рядок у верхньому регістрі: \"" + upperCaseString + "\"");

        String lowerCaseString = inputString.toLowerCase();
        System.out.println("8. Рядок у нижньому регістрі: \"" + lowerCaseString + "\"");

        int lengthOfJava = "Java".length();

        String stringBeforeJava = inputString.substring(0, javaPosition);
        String stringAfterJava = inputString.substring(javaPosition + lengthOfJava);

        String withoutJava = stringBeforeJava + stringAfterJava;
        System.out.println("9. Рядок без підрядка \"Java\": \"" + withoutJava + "\"");
    }

    public static void main(String[] args) {
        String testString = "I learn Java!!!";
        practiceStringMethods(testString);
    }
}