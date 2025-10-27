package com.example.e_commerce.Customer.ShippingAddress;

import com.example.e_commerce.Customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShippingAddressRepository extends JpaRepository<ShippingAddress, Integer> {

    ShippingAddress findByCustomer(Customer customer);
}
