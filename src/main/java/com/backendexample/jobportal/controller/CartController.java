package com.backendexample.jobportal.controller;

import com.backendexample.jobportal.model.Cart;
import com.backendexample.jobportal.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import com.backendexample.jobportal.repository.UserRepository;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final UserRepository userRepo;

    private Long getUserId(UserDetails ud) {
        return userRepo.findByEmail(ud.getUsername()).orElseThrow().getId();
    }

    @GetMapping
    public Cart getCart(@AuthenticationPrincipal UserDetails ud) {
        return cartService.getCartByUser(getUserId(ud));
    }

    @PostMapping("/add")
    public Cart addItem(@AuthenticationPrincipal UserDetails ud,
                        @RequestParam Long productId,
                        @RequestParam int quantity) {
        return cartService.addItem(getUserId(ud), productId, quantity);
    }

    @DeleteMapping("/remove/{itemId}")
    public Cart removeItem(@AuthenticationPrincipal UserDetails ud,
                           @PathVariable Long itemId) {
        return cartService.removeItem(getUserId(ud), itemId);
    }
}