package com.store.service;

import com.store.model.Order;

import java.util.List;

/**
 * Order service contract for checkout and stock handling.
 */
public interface IOrderService {
    void createOrder(Order order) throws Exception;

    Order getOrderById(String orderId) throws Exception;

    List<Order> getAllOrders();

    void checkout(String orderId) throws Exception;
}