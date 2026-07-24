package com.codegnan.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.ecommerce.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}