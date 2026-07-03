package com.store.ui;

import com.store.model.Order;
import com.store.model.Product;
import com.store.repository.GenericRepository;
import com.store.repository.IRepository;
import com.store.service.IOrderService;
import com.store.service.IProductService;
import com.store.service.OrderServiceImpl;
import com.store.service.ProductServiceImpl;

import java.nio.file.Path;

/**
 * Application entry point and manual dependency wiring.
 */
public class Main {
    public static void main(String[] args) {
        Path productDataFilePath = Path.of("data", "products.csv");

        IRepository<Product, String> productRepository = new GenericRepository<>() {
            @Override
            protected String getId(Product entity) {
                return entity.getId();
            }
        };

        IRepository<Order, String> orderRepository = new GenericRepository<>() {
            @Override
            protected String getId(Order entity) {
                return entity.getId();
            }
        };

        IProductService productService = new ProductServiceImpl(productRepository, productDataFilePath);
        IOrderService orderService = new OrderServiceImpl(orderRepository, productRepository);

        MenuConsole menuConsole = new MenuConsole(productService, orderService);
        menuConsole.start();
    }
}