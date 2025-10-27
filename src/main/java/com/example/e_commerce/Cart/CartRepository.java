package com.example.e_commerce.Cart;

import com.example.e_commerce.Customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, String> {
    Cart findByCustomerId(Customer customer);
}
