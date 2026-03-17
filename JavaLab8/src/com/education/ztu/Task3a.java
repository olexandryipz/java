package com.education.ztu;

import java.util.function.Predicate;

public class Task3a {
    public static void main(String[] args) {
        Predicate<String> isConvertibleToNumber = str -> {
            if (str == null || str.isEmpty()) {
                return false;
            }
            try {
                Double.parseDouble(str);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        };

        String str1 = "123.45";
        String str2 = "abc";
        String str3 = "99";

        System.out.println("Рядок \"" + str1 + "\" можна перетворити до числа: " + isConvertibleToNumber.test(str1));
        System.out.println("Рядок \"" + str2 + "\" можна перетворити до числа: " + isConvertibleToNumber.test(str2));
        System.out.println("Рядок \"" + str3 + "\" можна перетворити до числа: " + isConvertibleToNumber.test(str3));

        Predicate<String> isLongerThanFive = str -> str.length() > 5;
        Predicate<String> isConvertibleAndLongerThanFive = isConvertibleToNumber.and(isLongerThanFive);

        String str4 = "123456";
        String str5 = "123";

        System.out.println("\nРядок \"" + str4 + "\" є числом та довший за 5: " + isConvertibleAndLongerThanFive.test(str4));
        System.out.println("Рядок \"" + str5 + "\" є числом та довший за 5: " + isConvertibleAndLongerThanFive.test(str5));
    }
}