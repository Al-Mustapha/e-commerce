package com.example.e_commerce.Cart;

import com.example.e_commerce.Customer.Customer;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Cart {
    @Id
    private String cartId = generateCartId();

    @OneToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "customer"
    )
    private Customer customerId;
    private Date createdAt;

    public Cart(Customer customerId, Date createdAt) {
        this.customerId = customerId;
        this.createdAt = createdAt;
    }

    public Cart() {
    }

    private String generateCartId() {
        return "CART-" + (int)(Math.random() * 10000);
    }

    public String getCartId() {
        return cartId;
    }

    public void setCartId(String cartId) {
        this.cartId = cartId;
    }

    public Customer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Customer customerId) {
        this.customerId = customerId;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
