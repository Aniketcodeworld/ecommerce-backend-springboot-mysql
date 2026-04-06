package com.backendexample.jobportal.service;

import com.backendexample.jobportal.model.*;
import com.backendexample.jobportal.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final CartService cartService;
    private final UserRepository userRepo;

    @Transactional
    public Order checkout(Long userId, String shippingAddress) {
        Cart cart = cartService.getCartByUser(userId);
        if (cart.getItems().isEmpty()) throw new RuntimeException("Cart is empty");

        User user = userRepo.findById(userId).orElseThrow();

        List<OrderItem> orderItems = cart.getItems().stream().map(ci ->
                OrderItem.builder()
                        .product(ci.getProduct())
                        .quantity(ci.getQuantity())
                        .priceAtPurchase(ci.getProduct().getPrice())
                        .build()
        ).collect(Collectors.toList());

        Order order = Order.builder()
                .user(user)
                .items(orderItems)
                .totalAmount(cart.getTotal())
                .shippingAddress(shippingAddress)
                .status(Order.OrderStatus.PLACED)
                .build();

        orderItems.forEach(i -> i.setOrder(order));
        Order saved = orderRepo.save(order);

        cartService.clearCart(cart);
        return saved;
    }

    public List<Order> getUserOrders(Long userId) {
        return orderRepo.findByUserId(userId);
    }

    public Order getOrderById(Long orderId) {
        return orderRepo.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // ADMIN: update order status
    public Order updateStatus(Long orderId, Order.OrderStatus status) {
        Order order = getOrderById(orderId);
        order.setStatus(status);
        return orderRepo.save(order);
    }

    public List<Order> getAllOrders() { return orderRepo.findAll(); }
}