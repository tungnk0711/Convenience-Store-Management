package com.store.service;

import com.store.exception.InsufficientStockException;
import com.store.model.Order;
import com.store.model.OrderItem;
import com.store.model.Product;
import com.store.repository.IRepository;

import java.util.List;

/**
 * Order business service implementation.
 */
public class OrderServiceImpl implements IOrderService {
    private final IRepository<Order, String> orderRepository;
    private final IRepository<Product, String> productRepository;

    public OrderServiceImpl(
            IRepository<Order, String> orderRepository,
            IRepository<Product, String> productRepository
    ) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void createOrder(Order order) throws Exception {
        // TODO: Students implement this
        orderRepository.create(order);
    }

    @Override
    public Order getOrderById(String orderId) throws Exception {
        // TODO: Students implement this
        return orderRepository.readById(orderId);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.readAll();
    }

    @Override
    public void checkout(String orderId) throws Exception {
        Order order = getOrderById(orderId);
        if (order == null) {
            return;
        }

        for (OrderItem item : order.getItems()) {
            Product product = item.getProduct();
            if (product.getQuantity() < item.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock for product: " + product.getId());
            }
            // TODO: Students implement this
            product.setQuantity(product.getQuantity() - item.getQuantity());
            productRepository.update(product.getId(), product);
        }

        // TODO: Students implement this
        orderRepository.update(orderId, order);
    }
}