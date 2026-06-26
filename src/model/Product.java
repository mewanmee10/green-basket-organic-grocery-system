/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

public class Product implements Serializable {

    private String name;
    private String category;
    private String supplier;
    private double price;
    private int quantity;
    private int reorderLevel;

    // Constructor
    public Product(String name, String category, String supplier, double price) {
        this.name = name;
        this.category = category;
        this.supplier = supplier;
        this.price = price;
        this.quantity = 0;
        this.reorderLevel = 10;
    }

    // Constructor with inventory fields
    public Product(String name, String category, String supplier, double price, int quantity, int reorderLevel) {
        this.name = name;
        this.category = category;
        this.supplier = supplier;
        this.price = price;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
    }

    // Encapsulation using getters and setters
    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getSupplier() {
        return supplier;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    public String getStatus() {
        if (quantity <= 0) {
            return "Out of Stock";
        } else if (quantity < reorderLevel) {
            return "Low Stock";
        } else {
            return "In Stock";
        }
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", supplier='" + supplier + '\'' +
                ", price=" + price +
                '}';
    }
}
