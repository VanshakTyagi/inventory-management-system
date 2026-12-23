package com.example.P1InventoryManagementSystem.controller;

import com.example.P1InventoryManagementSystem.entity.Product;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.P1InventoryManagementSystem.service.ProductService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct (@RequestBody @Valid Product product){
        Product productResp = productService.createProduct(product);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productResp);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> productResp = productService.getAllProducts();

        if(productResp.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(productResp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductByID(@PathVariable Long id){
        Product productResp = productService.getProductByID(id);

        if(productResp == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(productResp);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,
                                                 @RequestBody @Valid Product productReq){
        Product productResp = productService.updateProduct(id, productReq);

        if(productReq == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(productResp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        Product productResp = productService.deleteProduct(id);

        if(productResp == null){
            ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Product removed.");
    }
}
