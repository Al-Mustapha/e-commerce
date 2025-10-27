package com.example.e_commerce.Customer.AccountVerification;

import com.example.e_commerce.Customer.Customer;
import jakarta.persistence.*;

import java.util.Calendar;
import java.util.Date;

@Entity
public class AccountVerification {

    @Id
    private String id = generationVerificationId();
    private String token;
    private Date expirationTime = calculateExpirationTime();

    @OneToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "customer"
    )
    private Customer customer;

    public String generationVerificationId(){
        return "VER-" + (int)(Math.random() * 10000);
    }

    public Date calculateExpirationTime(){
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(new Date().getTime());
        calendar.add(calendar.MINUTE, 10);
        return new Date(calendar.getTime().getTime());
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Date getExpirationTime() {
        return expirationTime;
    }

    public void setExpirationTime(Date expirationTime) {
        this.expirationTime = expirationTime;
    }

    public Customer getUser() {
        return customer;
    }

    public void setUser(Customer customer) {
        this.customer = customer;
    }

    public AccountVerification(String token, Customer customer) {
        this.token = token;
        this.customer = customer;
    }

    public AccountVerification() {
    }
}
