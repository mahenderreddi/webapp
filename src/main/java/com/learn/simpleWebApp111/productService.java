package com.learn.simpleWebApp111;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class productService {
List<Product> products = new ArrayList<>(Arrays.asList(new Product(101, "Iphone", 5000),
        new Product(102, "Laptop", 800),
        new Product(103,"BOOK", 700)));
   public List<Product> getProducts() {
       return  products;
   }

   public Product getProductById(int prodId) {
       return products.stream()
               .filter(p -> p.getProdId() == prodId)
               .findFirst().get();
   }

   public void addProduct(Product prod) {
       products.add(prod);
   }
}
