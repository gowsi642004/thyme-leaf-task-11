package com.example.productcatalog.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.productcatalog.Entity.Product;
import com.example.productcatalog.Service.ProductService;
import org.springframework.ui.Model;


@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // 1️⃣ First page (Add / Display options)
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // 2️⃣ Show add product form
    @GetMapping("/add-product")
    public String addProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    // 3️⃣ Save product
    @PostMapping("/save-product")
    public String saveProduct(@ModelAttribute Product product) {
        productService.saveProduct(product);
        return "redirect:/";
    }

    // 4️⃣ Display all products
    @GetMapping("/products")
    public String displayProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "display-product";
    }
}
