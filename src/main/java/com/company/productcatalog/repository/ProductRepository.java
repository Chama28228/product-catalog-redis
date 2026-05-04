package com.company.productcatalog.repository;

import com.company.productcatalog.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Filter by category
    List<Product> findByCategory(String category);

    // Search by name
    List<Product> findByNameContainingIgnoreCase(String name);

    // Filter by price range
    List<Product> findByPriceBetween(Double min, Double max);
}