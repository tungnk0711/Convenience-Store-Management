package com.store.service;

import com.store.model.Product;

import java.util.List;

/**
 * Product service contract for domain business rules.
 */
public interface IProductService {
    void createProduct(Product product) throws Exception;

    List<Product> getAllProducts();

    Product getProductById(String productId) throws Exception;

    void updateProduct(String productId, Product product) throws Exception;

    void deleteProduct(String productId) throws Exception;

    boolean isExpired(Product product);

    double calculateFinalSellingPrice(Product product, double taxRate);
}