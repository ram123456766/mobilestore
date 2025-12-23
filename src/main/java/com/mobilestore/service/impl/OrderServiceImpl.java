package com.mobilestore.service.impl;

import com.mobilestore.dto.OrderRequest;
import com.mobilestore.entity.CartItem;
import com.mobilestore.entity.Mobile;
import com.mobilestore.entity.Order;
import com.mobilestore.entity.OrderItem;
import com.mobilestore.repository.CartRepository;
import com.mobilestore.repository.MobileRepository;
import com.mobilestore.repository.OrderRepository;
import com.mobilestore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private MobileRepository mobileRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Override
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }


    @Override
    public Order placeOrderFromCart(OrderRequest request) {

        List<CartItem> cartItems = cartRepo.findAll();
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty, cannot place order");
        }

        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setEmail(request.getEmail());
        order.setAddressLine(request.getAddressLine());
        order.setCity(request.getCity());
        order.setState(request.getState());
        order.setZipCode(request.getZipCode());
        order.setPaymentMethod(request.getPaymentMethod());

        double total = 0.0;

        for (CartItem cartItem : cartItems) {
            Mobile mobile = cartItem.getMobile();

            // reduce stock
            if (mobile.getStock() < cartItem.getQuantity()) {
                throw new RuntimeException("Not enough stock for " + mobile.getModel());
            }
            mobile.setStock(mobile.getStock() - cartItem.getQuantity());
            mobileRepo.save(mobile);

            // create order item
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setMobileBrand(mobile.getBrand());
            oi.setMobileModel(mobile.getModel());
            oi.setPrice(mobile.getPrice());
            oi.setQuantity(cartItem.getQuantity());

            order.getItems().add(oi);

            total += mobile.getPrice() * cartItem.getQuantity();
        }

        order.setTotalAmount(total);

        // save order + items
        Order savedOrder = orderRepo.save(order);

        // clear cart
        cartRepo.deleteAll();

        return savedOrder;
    }
}
