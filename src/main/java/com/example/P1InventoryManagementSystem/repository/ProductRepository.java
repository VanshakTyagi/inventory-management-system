package com.example.P1InventoryManagementSystem.repository;

import com.example.P1InventoryManagementSystem.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(Long id);

    boolean existsBySku(String sku);

}
