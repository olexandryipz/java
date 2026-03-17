package com.education.ztu;

import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;
import java.util.ResourceBundle;

public class Task4 {

    private static final String BUNDLE_NAME = "messages";
    private static final String LINE = "=========================================================";
    private static final String SEPARATOR = "---------------------------------------------------------";

    private static final Item[] ITEMS = new Item[] {
            new Item("item_jeans", "category_clothing_f", 1500.78),
            new Item("item_skirt", "category_clothing_f", 1000.56),
            new Item("item_tie", "category_clothing_m", 500.78),
            new Item("item_tshirt", "category_clothing_m", 350.25),
            new Item("item_sweater", "category_clothing_f", 899.99),
            new Item("item_socks", "category_accessories", 120.00),
            new Item("item_coat", "category_clothing_f", 3500.00),
            new Item("item_boots", "category_shoes", 2200.50),
            new Item("item_belt", "category_accessories", 450.00),
            new Item("item_gloves", "category_accessories", 280.99)
    };

    static class Item {
        String name;
        String categoryKey;
        double price;

        public Item(String name, String categoryKey, double price) {
            this.name = name;
            this.categoryKey = categoryKey;
            this.price = price;
        }
    }

    public static void printLocalizedReceipt(Locale locale) {

        ResourceBundle bundle = ResourceBundle.getBundle(BUNDLE_NAME, locale);
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(locale);

        Date purchaseDate = new Date();
        double totalSum = 0.0;

        System.out.println("\n" + LINE);
        System.out.println("Локалізація: " + locale.getDisplayLanguage(Locale.ROOT) + " (" + locale.toString() + ")");
        System.out.println(LINE);

        System.out.println(String.format("%73s", bundle.getString("title")));

        System.out.println(String.format("%-25s %48s",
                bundle.getString("date_time") + ":",
                String.format(locale, "%tD %tT", purchaseDate, purchaseDate)));
        System.out.println(LINE);

        String headerFormat = "%-4s %-20s %-20s %10s%n";
        System.out.printf(headerFormat,
                bundle.getString("num"),
                bundle.getString("item"),
                bundle.getString("category"),
                bundle.getString("price"));
        System.out.println(SEPARATOR);

        for (int i = 0; i < ITEMS.length; i++) {
            Item item = ITEMS[i];
            totalSum += item.price;

            String localizedItemName = bundle.getString(item.name);
            String localizedCategory = bundle.getString(item.categoryKey);
            String formattedPrice = currencyFormatter.format(item.price);

            String itemLine = String.format("%-4d %-20s %-20s %12s%n",
                    i + 1, localizedItemName, localizedCategory, formattedPrice);
            System.out.print(itemLine);
        }

        System.out.println(LINE);
        String formattedTotal = currencyFormatter.format(totalSum);

        String totalFormat = "%-25s %48s%n";
        System.out.printf(totalFormat, bundle.getString("total") + ":", formattedTotal);
        System.out.println(LINE);
    }

    public static void main(String[] args) {
        Locale ukraine = new Locale("uk", "UA");
        Locale usa = new Locale("en", "US");
        Locale france = new Locale("fr", "FR");

        printLocalizedReceipt(ukraine);
        printLocalizedReceipt(usa);
        printLocalizedReceipt(france);
    }
}