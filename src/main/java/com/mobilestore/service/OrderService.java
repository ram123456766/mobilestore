package com.mobilestore.service;

import com.mobilestore.dto.OrderRequest;
import com.mobilestore.entity.Order;
import java.util.List;

public interface OrderService {
    Order placeOrderFromCart(OrderRequest request);
    List<Order> getAllOrders();
    Order getOrderById(Long id);

}
