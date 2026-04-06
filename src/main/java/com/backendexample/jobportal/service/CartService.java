package com.backendexample.jobportal.service;

import com.backendexample.jobportal.model.*;
import com.backendexample.jobportal.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepo;
    private final ProductRepository productRepo;
    private final CartItemRepository cartItemRepo;

    public Cart getCartByUser(Long userId) {
        return cartRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    public Cart addItem(Long userId, Long productId, int quantity) {
        Cart cart = getCartByUser(userId);
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check if item already in cart
        cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .ifPresentOrElse(
                        i -> i.setQuantity(i.getQuantity() + quantity),
                        () -> cart.getItems().add(
                                CartItem.builder().cart(cart).product(product).quantity(quantity).build()
                        )
                );
        return cartRepo.save(cart);
    }

    public Cart removeItem(Long userId, Long cartItemId) {
        Cart cart = getCartByUser(userId);
        cart.getItems().removeIf(i -> i.getId().equals(cartItemId));
        return cartRepo.save(cart);
    }

    public void clearCart(Cart cart) {
        cart.getItems().clear();
        cartRepo.save(cart);
    }
}