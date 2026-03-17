package com.education.ztu;

import java.util.Date;
import java.util.Locale;

public class Task3 {

    private static final String LINE = "=========================================================";
    private static final String SEPARATOR = "---------------------------------------------------------";

    static class Item {
        String name;
        String category;
        double price;

        public Item(String name, String category, double price) {
            this.name = name;
            this.category = category;
            this.price = price;
        }
    }

    public static void printReceipt() {
        // Вихідні дані (доповнені до 10 шт.)
        Item[] items = new Item[] {
                new Item("Джинси", "Жіночий одяг", 1500.78),
                new Item("Спідниця", "Жіночий одяг", 1000.56),
                new Item("Краватка", "Чоловічий одяг", 500.78),
                new Item("Футболка", "Чоловічий одяг", 350.25),
                new Item("Светр", "Жіночий одяг", 899.99),
                new Item("Шкарпетки (3п)", "Аксесуари", 120.00),
                new Item("Пальто", "Жіночий одяг", 3500.00),
                new Item("Черевики", "Взуття", 2200.50),
                new Item("Ремінь", "Аксесуари", 450.00),
                new Item("Рукавички", "Аксесуари", 280.99)
        };

        Date purchaseDate = new Date();

        Locale locale = new Locale("uk", "UA");

        System.out.println(LINE);
        String dateLine = String.format(locale, "Дата та час покупки:%51tF %tT", purchaseDate, purchaseDate);
        System.out.println(dateLine);
        System.out.println(LINE);

        String headerFormat = "%-4s %-20s %-20s %10s%n";
        System.out.printf(headerFormat, "№", "Товар", "Категорія", "Ціна");
        System.out.println(SEPARATOR);

        double totalSum = 0.0;
        String itemFormat = "%-4d %-20s %-20s %10.2f \u20B4%n";

        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            totalSum += item.price;
            System.out.printf(locale, itemFormat,
                    i + 1, item.name, item.category, item.price);
        }

        System.out.println(LINE);
        String totalFormat = "%-25s %46.2f \u20B4%n";
        System.out.printf(locale, totalFormat, "Разом:", totalSum);
        System.out.println(LINE);
    }

    public static void main(String[] args) {
        printReceipt();
    }
}