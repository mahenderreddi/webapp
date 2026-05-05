package com.learn.simpleWebApp111;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
@Autowired
 productService service;

    @RequestMapping("/products")
    public List<Product> getProducts()
    {
        return service.getProducts();
    }
    @GetMapping("/products/{prodId}")
    public Product getProductById( @PathVariable int prodId) {
        return service.getProductById(prodId);
    }
     @PostMapping("/proucts")
    public void addProduct(@RequestBody Product prod) {
        service.addProduct(prod);
    }
}
