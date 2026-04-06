// CartItemRepository.java
package com.backendexample.jobportal.repository;
import com.backendexample.jobportal.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {}