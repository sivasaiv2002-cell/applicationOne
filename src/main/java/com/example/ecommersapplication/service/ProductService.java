package com.example.ecommersapplication.service;

import com.example.ecommersapplication.entity.Product;
import com.example.ecommersapplication.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product saveProduct(Product product){
        return productRepository.save(product);
    }

    public Product getProductById(Long id){
        return productRepository.findById(id).orElse(null);
    }

    public List<Product> getAllProduct(){
        return productRepository.findAll();
    }
    public Product updateProduct(Long id, Product product){
        Optional<Product> existingProduct = productRepository.findById(id);
        if(existingProduct.isPresent()){
            Product updateProduct = existingProduct.get();
            updateProduct.setName(product.getName());
            updateProduct.setPrice(product.getPrice());
            updateProduct.setDescription(product.getDescription());
            updateProduct.setStockQuantity(product.getStockQuantity());
            return productRepository.save(updateProduct);
        }
        else{
            return null;
        }
    }
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }



}
