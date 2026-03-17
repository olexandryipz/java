package com.education.ztu;

public class Product {
    private String name;
    private double price;
    private String brand;
    private int count;

    public Product(String name, double price, String brand, int count) {
        this.name = name;
        this.price = price;
        this.brand = brand;
        this.count = count;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getBrand() { return brand; }
    public int getCount() { return count; }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", brand='" + brand + '\'' +
                ", count=" + count +
                '}';
    }
}