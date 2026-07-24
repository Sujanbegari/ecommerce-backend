package com.codegnan.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.ecommerce.entity.Product;
import com.codegnan.ecommerce.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // GET Product By ID
    public Product getProductById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE Product
    public Product updateProduct(Long id, Product product) {

        Product existingProduct = repository.findById(id).orElse(null);

        if (existingProduct != null) {
            existingProduct.setName(product.getName());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setQuantity(product.getQuantity());

            return repository.save(existingProduct);
        }

        return null;
    }

    // DELETE Product
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}