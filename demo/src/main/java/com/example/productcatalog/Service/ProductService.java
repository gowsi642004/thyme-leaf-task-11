package com.example.productcatalog.Service;

import java.util.List;

import com.example.productcatalog.Entity.Product;

public interface ProductService {

    void saveProduct(Product product);

    List<Product> getAllProducts();

    List<Product> getProductsByCategory(String category);
}
