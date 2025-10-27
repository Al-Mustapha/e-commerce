package com.example.e_commerce.Customer.ShippingAddress;

import com.example.e_commerce.Customer.Customer;
import jakarta.persistence.*;
import lombok.Builder;

@Entity
@Builder
public class ShippingAddress {

    @Id
    @SequenceGenerator(
            name = "addressId",
            sequenceName = "addressId",
            allocationSize = 1
    )
    @GeneratedValue(
            generator = "addressId"
    )
    private Integer id;
    @Column(nullable = false)
    private String country;
    @Column(nullable = false)
    private String state;
    @Column(nullable = false)
    private String city;
    private String postalCode;

    @OneToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinColumn(
            name = "customer"
    )
    private Customer customer;

    public ShippingAddress() {

    }

    public ShippingAddress(String country, String state, String city, String postalCode) {
        this.country = country;
        this.state = state;
        this.city = city;
        this.postalCode = postalCode;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
