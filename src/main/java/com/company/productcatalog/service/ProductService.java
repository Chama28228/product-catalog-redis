package com.company.productcatalog.service;

import com.company.productcatalog.model.Product;
import com.company.productcatalog.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // ─── GET ALL ───
    @Cacheable(value = "products", key = "'all'")
    public List<Product> getAllProducts() {
        simulateSlowDB();
        return productRepository.findAll();
    }

    // ─── GET BY ID ───
    @Cacheable(value = "products", key = "#id")
    public Product getProductById(Long id) {
        simulateSlowDB();
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // ─── GET BY CATEGORY ───
    @Cacheable(value = "products", key = "'category_' + #category")
    public List<Product> getByCategory(String category) {
        simulateSlowDB();
        return productRepository.findByCategory(category);
    }

    // ─── SEARCH BY NAME ───
    @Cacheable(value = "products", key = "'search_' + #name")
    public List<Product> searchByName(String name) {
        simulateSlowDB();
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // ─── FILTER BY PRICE ───
    @Cacheable(value = "products", key = "'price_' + #min + '_' + #max")
    public List<Product> getByPriceRange(Double min, Double max) {
        simulateSlowDB();
        return productRepository.findByPriceBetween(min, max);
    }

    // ─── ADD PRODUCT ───
    @CacheEvict(value = "products", allEntries = true)
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // ─── UPDATE PRODUCT ───
    @CachePut(value = "products", key = "#id")
    public Product updateProduct(Long id, Product updated) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setStock(updated.getStock());
        return productRepository.save(existing);
    }

    // ─── DELETE PRODUCT ───
    @CacheEvict(value = "products", allEntries = true)
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Simulates slow DB — makes caching effect visible
    private void simulateSlowDB() {
        try {
            Thread.sleep(2000); // 2 second delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}