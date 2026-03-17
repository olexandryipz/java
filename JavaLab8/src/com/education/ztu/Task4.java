package com.education.ztu;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task4 {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Ноутбук", 25000.0, "BrandX", 5),
                new Product("Мишка", 500.0, "BrandY", 20),
                new Product("Клавіатура", 1200.0, "BrandX", 10),
                new Product("Монітор", 15000.0, "BrandZ", 3),
                new Product("Вебкамера", 800.0, "BrandY", 12),
                new Product("Навушники", 1800.0, "BrandX", 8)
        );

        System.out.println("1. Створення стріму з масиву Product");

        System.out.println("\n2. Отримати бреди зі стріму в консоль (map)");
        products.stream()
                .map(Product::getBrand)
                .distinct()
                .forEach(System.out::println);

        System.out.println("\n3. Отримати 2 товари, ціна яких менше 2000 (filter, limit)");
        List<Product> cheapProducts = products.stream()
                .filter(p -> p.getPrice() < 2000.0)
                .limit(2)
                .collect(Collectors.toList());
        cheapProducts.forEach(System.out::println);

        System.out.println("\n4. Отримати суму всіх видів товарів, що є на складі (reduce)");
        int totalCount = products.stream()
                .map(Product::getCount)
                .reduce(0, (accumulator, count) -> accumulator + count);
        System.out.println("Загальна кількість товарів на складі: " + totalCount);

        System.out.println("\n5. Згрупувати товари по бренду (Collectors.groupingBy())");
        Map<String, List<Product>> productsByBrand = products.stream()
                .collect(Collectors.groupingBy(Product::getBrand));
        productsByBrand.forEach((brand, list) -> {
            System.out.println("Бренд: " + brand);
            list.forEach(p -> System.out.println("  - " + p.getName()));
        });

        System.out.println("\n6. Відсортувати товари за зростанням ціни та повернути масив (sorted, Collectors)");
        Product[] sortedProductsArray = products.stream()
                .sorted((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .toArray(Product[]::new);
        Arrays.stream(sortedProductsArray).forEach(System.out::println);
    }
}