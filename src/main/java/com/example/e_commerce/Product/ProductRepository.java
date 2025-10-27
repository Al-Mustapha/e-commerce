package com.example.e_commerce.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

    public List<Product> findAllByCategory(String category);

    public List<Product> findAllByNameContainingIgnoreCase(String name);
}
