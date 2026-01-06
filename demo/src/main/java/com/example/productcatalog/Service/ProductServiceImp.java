package com.example.productcatalog.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.productcatalog.Entity.Product;
import com.example.productcatalog.Repository.ProductRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductServiceImp implements ProductService {

    private  ProductRepository productRepository;


    @Override
    public void saveProduct(Product product) {
         productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
             return productRepository.findAll();
    }
        

    @Override
    public List<Product> getProductsByCategory(String category) {
       
        return productRepository.findByCategory(category);
    }
}
