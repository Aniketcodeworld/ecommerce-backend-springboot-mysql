package com.backendexample.jobportal.controller;

import com.backendexample.jobportal.model.Order;
import com.backendexample.jobportal.service.OrderService;
import com.backendexample.jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepo;

    private Long getUserId(UserDetails ud) {
        return userRepo.findByEmail(ud.getUsername()).orElseThrow().getId();
    }

    @PostMapping("/checkout")
    public Order checkout(@AuthenticationPrincipal UserDetails ud,
                          @RequestParam String shippingAddress) {
        return orderService.checkout(getUserId(ud), shippingAddress);
    }

    @GetMapping
    public List<Order> myOrders(@AuthenticationPrincipal UserDetails ud) {
        return orderService.getUserOrders(getUserId(ud));
    }

    @GetMapping("/{id}")
    public Order trackOrder(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
}