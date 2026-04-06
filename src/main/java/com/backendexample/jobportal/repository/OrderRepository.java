// OrderRepository.java
package com.backendexample.jobportal.repository;
import com.backendexample.jobportal.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}