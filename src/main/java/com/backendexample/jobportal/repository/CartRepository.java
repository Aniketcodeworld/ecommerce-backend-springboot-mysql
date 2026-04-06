// CartRepository.java
package com.backendexample.jobportal.repository;
import com.backendexample.jobportal.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUserId(Long userId);
}