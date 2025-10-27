package com.example.e_commerce.Product;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "product")
@Data
public class Product {
    @Id
    private String productId = generateProductId();
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "category")
    private String category;
    @Column(name = "price", nullable = false)
    private Integer price;
    @Column(name = "description", nullable = false)
    private String description;
    private boolean available;
    private Integer quantityAvailable;

    public String generateProductId(){
        return "PROD-" + (int)(Math.random() * 10000);
    }

    public Product() {
    }

    public Product(String name, String category, Integer price, String description, boolean available, Integer quantityAvailable) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
        this.available = available;
        this.quantityAvailable = quantityAvailable;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Integer getQuantityAvailable() {
        return quantityAvailable;
    }

    public void setQuantityAvailable(Integer quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }
}
