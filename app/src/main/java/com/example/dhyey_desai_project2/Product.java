package com.example.dhyey_desai_project2;

public class Product {
    private String name;
    private String shortdesc;
    private String price;
    private String longdesc;
    private String imageUrl;
    private int quantity; // Added missing quantity field

    // No-argument constructor required by Firebase
    public Product() {}

    // Constructor with parameters
    public Product(String name, String shortdesc, String price, String longdesc, String imageUrl, int quantity) {
        this.name = name;
        this.shortdesc = shortdesc;
        this.price = price;
        this.longdesc = longdesc;
        this.imageUrl = imageUrl;
        this.quantity = quantity; // Initialize quantity
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShortdesc() {
        return shortdesc;
    }

    public void setShortdesc(String shortdesc) {
        this.shortdesc = shortdesc;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getLongdesc() {
        return longdesc;
    }

    public void setLongdesc(String longdesc) {
        this.longdesc = longdesc;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
