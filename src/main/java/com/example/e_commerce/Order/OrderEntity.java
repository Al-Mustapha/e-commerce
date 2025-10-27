package com.example.e_commerce.Order;

import com.example.e_commerce.Customer.Customer;
import com.example.e_commerce.Customer.ShippingAddress.ShippingAddress;
import com.example.e_commerce.Order.Payment.OrderPaymentStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class OrderEntity {

    @Id
    private String orderId = generateOrderId();

    @ManyToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinColumn(
            name = "customer"
    )
    private Customer customer;
    private Date orderDate;
    @Enumerated(EnumType.STRING)
    private OrderDeliveryStatus deliveryStatus;
    private Integer totalAmount;
    @Enumerated(EnumType.STRING)
    private OrderPaymentStatus paymentStatus;

    @ManyToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.EAGER
    )
    @JoinColumn(
            name = "shippingAddress"
    )
    private ShippingAddress shippingAddress;

    public String generateOrderId(){
        return "ORD-" + (int)(Math.random() * 10000);
    }

    public OrderEntity(String orderId, Customer customer, Date orderDate,
                       OrderDeliveryStatus deliveryStatus, Integer totalAmount,
                       OrderPaymentStatus paymentStatus, ShippingAddress shippingAddress) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderDate = orderDate;
        this.deliveryStatus = deliveryStatus;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.shippingAddress = shippingAddress;
    }

    public OrderEntity() {
    }

    public String getOrderId() {
        return orderId;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public OrderDeliveryStatus getDeliveryStatus() {
        return deliveryStatus;
    }

    public Integer getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Integer totalAmount) {
        this.totalAmount = totalAmount;
    }

    public OrderPaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setDeliveryStatus(OrderDeliveryStatus deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public void setPaymentStatus(OrderPaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public ShippingAddress getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(ShippingAddress shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public void addAmountToTotal(Integer amount){
        totalAmount += amount;
    }

    public void addShippingAddress(ShippingAddress shipp){

    }
}
