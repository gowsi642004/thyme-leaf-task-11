package com.example.productcatalog.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productcatalog.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Fetch products by category
    List<Product> findByCategory(String category);
}
