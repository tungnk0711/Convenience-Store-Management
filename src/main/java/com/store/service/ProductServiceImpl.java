package com.store.service;

import com.store.exception.ExpiredProductException;
import com.store.exception.ProductNotFoundException;
import com.store.model.Electronics;
import com.store.model.FreshFood;
import com.store.model.Product;
import com.store.repository.IRepository;
import com.store.util.FileHandler;

import java.io.IOException;
import java.time.LocalDate;
import java.nio.file.Path;
import java.util.List;

/**
 * Product business service implementation.
 */
public class ProductServiceImpl implements IProductService {
    private final IRepository<Product, String> productRepository;
    private final Path productDataFilePath;

    public ProductServiceImpl(IRepository<Product, String> productRepository) {
        this(productRepository, null);
    }

    public ProductServiceImpl(IRepository<Product, String> productRepository, Path productDataFilePath) {
        this.productRepository = productRepository;
        this.productDataFilePath = productDataFilePath;
    }

    @Override
    public void createProduct(Product product) throws Exception {
        validateProductForCreation(product);
        productRepository.create(product);
        persistProductsToFile(product.getId());
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.readAll();
    }

    @Override
    public Product getProductById(String productId) throws Exception {
        Product product = productRepository.readById(productId);
        if (product == null) {
            throw new ProductNotFoundException("Product not found: " + productId);
        }
        return product;
    }

    @Override
    public void updateProduct(String productId, Product product) throws Exception {
        // TODO: Students implement this
        productRepository.update(productId, product);
    }

    @Override
    public void deleteProduct(String productId) throws Exception {
        // TODO: Students implement this
        productRepository.delete(productId);
    }

    @Override
    public boolean isExpired(Product product) {
        if (product instanceof FreshFood freshFood) {
            // TODO: Students implement this
            return freshFood.getExpiryDate() != null && freshFood.getExpiryDate().isBefore(LocalDate.now());
        }
        return false;
    }

    @Override
    public double calculateFinalSellingPrice(Product product, double taxRate) {
        // TODO: Students implement this
        double baseSellingPrice = product.calculateSellingPrice();
        return baseSellingPrice + (baseSellingPrice * taxRate);
    }

    private void validateProductForCreation(Product product) throws ExpiredProductException {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null.");
        }
        if (product.getId() == null || product.getId().isBlank()) {
            throw new IllegalArgumentException("Product id is required.");
        }
        if (product.getName() == null || product.getName().isBlank()) {
            throw new IllegalArgumentException("Product name is required.");
        }
        if (product.getBasePrice() < 0) {
            throw new IllegalArgumentException("Base price must be >= 0.");
        }
        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity must be >= 0.");
        }

        if (product instanceof FreshFood freshFood) {
            if (freshFood.getExpiryDate() == null) {
                throw new IllegalArgumentException("Expiry date is required for fresh food.");
            }
            if (freshFood.getExpiryDate().isBefore(LocalDate.now())) {
                throw new ExpiredProductException("Cannot create expired fresh food product: " + product.getId());
            }
        }
    }

    private void persistProductsToFile(String createdProductId) throws Exception {
        if (productDataFilePath == null) {
            return;
        }

        try {
            FileHandler.writeToCsv(productDataFilePath, productRepository.readAll(), this::serializeProductForCsv);
        } catch (IOException ioException) {
            // Keep memory and file state consistent if persistence fails.
            productRepository.delete(createdProductId);
            throw new IOException("Failed to persist product to file: " + productDataFilePath, ioException);
        }
    }

    private String serializeProductForCsv(Product product) {
        if (product instanceof FreshFood freshFood) {
            return String.join(",",
                    "FRESH_FOOD",
                    csvEscape(product.getId()),
                    csvEscape(product.getName()),
                    String.valueOf(product.getBasePrice()),
                    String.valueOf(product.getQuantity()),
                    String.valueOf(freshFood.getExpiryDate())
            );
        }

        if (product instanceof Electronics electronics) {
            return String.join(",",
                    "ELECTRONICS",
                    csvEscape(product.getId()),
                    csvEscape(product.getName()),
                    String.valueOf(product.getBasePrice()),
                    String.valueOf(product.getQuantity()),
                    String.valueOf(electronics.getWarrantyMonths())
            );
        }

        return String.join(",",
                "PRODUCT",
                csvEscape(product.getId()),
                csvEscape(product.getName()),
                String.valueOf(product.getBasePrice()),
                String.valueOf(product.getQuantity())
        );
    }

    private String csvEscape(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}