package com.example.e_commerce.CartItem;

import com.example.e_commerce.Cart.Cart;
import com.example.e_commerce.Product.Product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIgnoreType;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class CartItem {
    @Id
    private String cartItemId = generateCartItemId();

    @ManyToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinColumn(
            name = "cartId"
    )
    private Cart cartId;

    @ManyToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinColumn(
            name = "productId"
    )
    private Product productId;
    private Integer quantity;

    private String name;
    private Integer price;
    private String category;
    private String description;

    public CartItem() {
    }

    public CartItem(Cart cartId, Product productId,
                    Integer quantity, String name, Integer price,
                    String category, String description) {
        this.cartId = cartId;
        this.productId = productId;
        this.quantity = quantity;
        this.name = name;
        this.price = price;
        this.category = category;
        this.description = description;
    }

    public String generateCartItemId(){
        return "CART-ITEM-" + (int)(Math.random() * 10000);
    }

    public String getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(String cartItemId) {
        this.cartItemId = cartItemId;
    }

    public Cart getCartId() {
        return cartId;
    }

    public void setCartId(Cart cartId) {
        this.cartId = cartId;
    }

    public Product getProductId() {
        return productId;
    }

    public void setProductId(Product productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

