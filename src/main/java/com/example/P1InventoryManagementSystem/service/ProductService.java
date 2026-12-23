package com.example.P1InventoryManagementSystem.service;

import com.example.P1InventoryManagementSystem.entity.Product;
import com.example.P1InventoryManagementSystem.exception.DuplicateIdException;
import com.example.P1InventoryManagementSystem.exception.DuplicateSkuException;
import org.springframework.stereotype.Service;
import com.example.P1InventoryManagementSystem.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(Product productReq){

        if(productRepository.existsBySku((productReq.getSku()))){
            throw new DuplicateSkuException(
                    "Product with SKU" + productReq.getSku() + " already exists."
            );
        }

        if (productRepository.existsById(productReq.getId())) {
            throw new DuplicateIdException(
                    "Product with ID " + productReq.getId()
                            + " already exists"
            );
        }
        productReq.setDeleted(false);

        return productRepository.save(productReq);
    }

    public List<Product> getAllProducts(){
        List<Product> productResp = productRepository.findAll();
        return productResp;
    }

    public Product getProductByID(Long id){
        Optional<Product> productResp = productRepository.findById(id);
        if(productResp.isEmpty()){
            return null;
        }
        return productResp.get();
    }

    public Product updateProduct(Long id, Product productReq){
        Optional<Product> existingProduct = productRepository.findById(id);

        if(existingProduct.isEmpty()){
            return null;
        }

        Product productToSave = existingProduct.get();

        productToSave.setCategory(productReq.getCategory());
        productToSave.setDescription(productReq.getDescription());
        productToSave.setName(productReq.getName());
        productToSave.setPrice(productReq.getPrice());
        productToSave.setQuantity(productReq.getQuantity());

        productToSave.setDeleted(false);

        Product productResp = productRepository.save(productToSave);

        return productResp;
    }

    public Product deleteProduct(Long id){
        Optional<Product> existingProduct = productRepository.findById(id);

        if(existingProduct.isEmpty()){
            return null;
        }

        Product productResp = existingProduct.get();
        productRepository.deleteById(id);
        return productResp;
    }
}
