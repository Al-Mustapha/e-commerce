//package com.example.e_commerce.Order.Payment;
//
//import com.example.e_commerce.Order.OrderEntity;
//import jakarta.persistence.*;
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//@Entity
//public class OrderPayment {
//
//    @Id
//    private String paymentId = generatedId();
//    private String name;
//    private Integer amount;
//    private String paymentReference;
//    private String customerEmail;
//    private LocalDate paymentDate = LocalDate.now();
//    private LocalDateTime  paymentTime = LocalDateTime.now();
//    @Enumerated(EnumType.STRING)
//    private OrderPaymentStatus paymentStatus;
//
//    @OneToOne(
//            cascade = CascadeType.ALL,
//            fetch = FetchType.LAZY
//    )
//    @JoinColumn(
//            name = "order"
//    )
//    private OrderEntity order;
//
//    public String generatedId(){
//        return "PAY-" + (int)(Math.random() * 10000);
//    }
//
//    public String getPaymentId() {
//        return paymentId;
//    }
//
//    public void setPaymentId(String paymentId) {
//        this.paymentId = paymentId;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public Integer getAmount() {
//        return amount;
//    }
//
//    public void setAmount(Integer amount) {
//        this.amount = amount;
//    }
//
//    public String getPaymentReference() {
//        return paymentReference;
//    }
//
//    public void setPaymentReference(String paymentReference) {
//        this.paymentReference = paymentReference;
//    }
//
//    public String getCustomerEmail() {
//        return customerEmail;
//    }
//
//    public void setCustomerEmail(String customerEmail) {
//        this.customerEmail = customerEmail;
//    }
//
//    public LocalDate getPaymentDate() {
//        return paymentDate;
//    }
//
//    public void setPaymentDate(LocalDate paymentDate) {
//        this.paymentDate = paymentDate;
//    }
//
//    public LocalDateTime getPaymentTime() {
//        return paymentTime;
//    }
//
//    public void setPaymentTime(LocalDateTime paymentTime) {
//        this.paymentTime = paymentTime;
//    }
//
//    public OrderPaymentStatus getPaymentStatus() {
//        return paymentStatus;
//    }
//
//    public void setPaymentStatus(OrderPaymentStatus paymentStatus) {
//        this.paymentStatus = paymentStatus;
//    }
//
//    public OrderEntity getOrder() {
//        return order;
//    }
//
//    public void setOrder(OrderEntity order) {
//        this.order = order;
//    }
//}
