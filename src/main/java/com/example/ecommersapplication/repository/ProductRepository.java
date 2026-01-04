package com.example.ecommersapplication.repository;

import com.example.ecommersapplication.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
