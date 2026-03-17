package com.education.ztu;

import java.util.*;
import java.util.stream.Collectors;

public class JavaLab5 {

    public static void main(String[] args) {

        Product p1 = new Product("Laptop", 1200.00, 5);
        Product p2 = new Product("Mouse", 25.50, 50);
        Product p3 = new Product("Keyboard", 75.00, 15);
        Product p4 = new Product("Monitor", 300.00, 10);
        Product p5 = new Product("Webcam", 50.00, 20);

        System.out.println("\nЗавдання 3: List (ArrayList)");
        task3_List(p1, p2, p3, p4, p5);

        System.out.println("\nЗавдання 4: Deque (ArrayDeque)");
        task4_Deque(p1, p2, p3);

        System.out.println("\nЗавдання 5: Set (TreeSet)");
        task5_Set(p1, p2, p3, p4, p5);

        System.out.println("\nЗавдання 6: Map (HashMap)");
        task6_Map(p1, p2, p3);

        System.out.println("\nЗавдання 7: Collections");
        task7_Collections(p1, p2, p3, p4, p5);
    }

    private static String productListNames(Collection<Product> products) {
        return products.stream().map(Product::getName).collect(Collectors.toList()).toString();
    }

    private static void task3_List(Product p1, Product p2, Product p3, Product p4, Product p5) {
        List<Product> products = new ArrayList<>();

        products.add(p1);
        products.add(p2);
        products.addAll(Arrays.asList(p3, p4));
        System.out.println("1. Після add/addAll: " + productListNames(products));

        System.out.println("2. Елемент за індексом 2: " + products.get(2).getName());
        System.out.println("3. Розмір: " + products.size());

        products.set(0, p5);
        System.out.println("4. Після set (p1 замінено на p5): " + productListNames(products));

        System.out.println("5. Індекс p2: " + products.indexOf(p2));
        System.out.println("6. Чи містить p1: " + products.contains(p1));

        products.remove(p5);
        System.out.println("7. Після remove(p5): " + productListNames(products));

        products.sort(Comparator.comparing(Product::getPrice));
        System.out.println("8. Після sort (за ціною): " + productListNames(products));

        List<Product> sub = products.subList(0, 2);
        System.out.println("9. subList (0 до 2): " + productListNames(sub));

        System.out.print("10. Iterator: ");
        for (Iterator<Product> it = products.iterator(); it.hasNext(); ) {
            System.out.print(it.next().getName() + " ");
        }
        System.out.println();

        products.retainAll(sub);
        System.out.println("11. Після retainAll (залишено тільки sub): " + productListNames(products));

        System.out.println("12. Чи порожній список: " + products.isEmpty());

        Object[] array = products.toArray();
        System.out.println("13. Масив (перший елемент): " + ((Product) array[0]).getName());

        products.clear();
        System.out.println("14. Після clear: " + productListNames(products));
        System.out.println("15. Чи порожній список: " + products.isEmpty());
    }

    private static void task4_Deque(Product p1, Product p2, Product p3) {
        Deque<Product> productsDeque = new ArrayDeque<>();

        productsDeque.push(p1);
        productsDeque.push(p2);
        System.out.println("1. Після push: " + productListNames(productsDeque));

        productsDeque.offerLast(p3);
        System.out.println("2. Після offerLast: " + productListNames(productsDeque));

        System.out.println("3. getFirst: " + productsDeque.getFirst().getName());
        System.out.println("4. Deque після getFirst: " + productListNames(productsDeque));

        System.out.println("5. peekLast: " + productsDeque.peekLast().getName());

        Product popped = productsDeque.pop();
        System.out.println("6. pop: " + popped.getName());
        System.out.println("7. Deque після pop: " + productListNames(productsDeque));

        Product removed = productsDeque.removeLast();
        System.out.println("8. removeLast: " + removed.getName());
        System.out.println("9. Deque після removeLast: " + productListNames(productsDeque));

        Product polled = productsDeque.pollLast();
        System.out.println("10. pollLast: " + (polled != null ? polled.getName() : "null"));
        System.out.println("11. Deque після pollLast: " + productListNames(productsDeque));

        System.out.println("12. pollLast на порожньому Deque: " + productsDeque.pollLast());
    }

    private static void task5_Set(Product p1, Product p2, Product p3, Product p4, Product p5) {
        TreeSet<Product> productsSet = new TreeSet<>();

        productsSet.add(p1);
        productsSet.add(p4);
        productsSet.add(p3);
        productsSet.add(p5);
        productsSet.add(p2);
        productsSet.add(new Product("Laptop", 1200.00, 5));

        System.out.println("1. TreeSet (відсортований): " + productListNames(productsSet));

        System.out.println("2. first (найменший): " + productsSet.first().getName());
        System.out.println("3. last (найбільший): " + productsSet.last().getName());

        Product higher = productsSet.higher(p3);
        System.out.println("4. higher (після Keyboard): " + (higher != null ? higher.getName() : "null"));

        Product lower = productsSet.lower(p3);
        System.out.println("5. lower (до Keyboard): " + (lower != null ? lower.getName() : "null"));

        Product ceiling = productsSet.ceiling(p3);
        System.out.println("6. ceiling (Keyboard): " + (ceiling != null ? ceiling.getName() : "null"));

        Product floor = productsSet.floor(p3);
        System.out.println("7. floor (Keyboard): " + (floor != null ? floor.getName() : "null"));

        System.out.println("8. headSet (до Monitor): " + productListNames(productsSet.headSet(p4)));
        System.out.println("9. tailSet (від Mouse): " + productListNames(productsSet.tailSet(p2)));

        System.out.println("10. subSet (від Laptop до Webcam): " + productListNames(productsSet.subSet(p1, p5)));

        Product polledFirst = productsSet.pollFirst();
        System.out.println("11. pollFirst: " + (polledFirst != null ? polledFirst.getName() : "null"));

        Product polledLast = productsSet.pollLast();
        System.out.println("12. pollLast: " + (polledLast != null ? polledLast.getName() : "null"));

        System.out.println("13. descendingSet: " + productListNames(productsSet.descendingSet()));
    }

    private static void task6_Map(Product p1, Product p2, Product p3) {
        Map<String, Product> productMap = new HashMap<>();

        productMap.put(p1.getName(), p1);
        productMap.put(p2.getName(), p2);
        productMap.put(p3.getName(), p3);
        System.out.println("1. Початкова Map: " + productMap);

        System.out.println("2. get('Mouse'): " + productMap.get("Mouse"));
        System.out.println("3. containsKey('Keyboard'): " + productMap.containsKey("Keyboard"));

        System.out.println("4. getOrDefault('Tablet'): " + productMap.getOrDefault("Tablet", p1));

        Product p4_temp = new Product("Monitor", 300.00, 10);
        productMap.putIfAbsent(p4_temp.getName(), p4_temp);
        productMap.putIfAbsent(p1.getName(), p1);
        System.out.println("5. Після putIfAbsent('Monitor'): " + productMap);

        productMap.remove("Mouse");
        System.out.println("6. Після remove('Mouse'): " + productMap);

        System.out.println("7. keySet (ключі): " + productMap.keySet());
        System.out.println("8. values (значення): " + productMap.values());

        System.out.println("9. entrySet:");
        for (Map.Entry<String, Product> entry : productMap.entrySet()) {
            System.out.println("  Key: " + entry.getKey() + ", Value: " + entry.getValue());
            if (entry.getKey().equals("Laptop")) {
                Product oldLaptop = entry.getValue();
                Product newLaptop = new Product(oldLaptop.getName(), oldLaptop.getPrice() * 0.9, oldLaptop.getStock());
                entry.setValue(newLaptop);
            }
        }
        System.out.println("10. Після setValue (Laptop -10%): " + productMap.get("Laptop"));

        System.out.println("11. size: " + productMap.size());
        productMap.clear();
        System.out.println("12. Після clear: " + productMap);
    }

    private static void task7_Collections(Product p1, Product p2, Product p3, Product p4, Product p5) {
        List<Product> productsList = new ArrayList<>(Arrays.asList(p1, p2, p3, p4, p5));
        System.out.println("1. Початковий список: " + productListNames(productsList));

        Collections.sort(productsList);
        System.out.println("2. Після sort: " + productListNames(productsList));

        int index = Collections.binarySearch(productsList, p3);
        System.out.println("3. binarySearch('Keyboard'): " + index);

        Collections.reverse(productsList);
        System.out.println("4. Після reverse: " + productListNames(productsList));

        Collections.shuffle(productsList);
        System.out.println("5. Після shuffle (випадковий порядок): " + productListNames(productsList));

        System.out.println("6. max (за назвою): " + Collections.max(productsList).getName());
        System.out.println("7. min (за назвою): " + Collections.min(productsList).getName());

        productsList.add(p1);
        System.out.println("8. frequency('Laptop'): " + Collections.frequency(productsList, p1));

        Collections.fill(productsList, p5);
        System.out.println("9. Після fill: " + productListNames(productsList));

        List<Product> destination = new ArrayList<>(Collections.nCopies(productsList.size(), null));
        Collections.copy(destination, productsList);
        System.out.println("10. Після copy (перший елемент в destination): " + destination.get(0).getName());

        Collections.rotate(productsList, 1);
        System.out.println("11. Після rotate(1): " + productListNames(productsList));

        Collection<Product> checkedList = Collections.checkedCollection(new ArrayList<>(), Product.class);
        System.out.println("12. checkedCollection створено.");
    }
}