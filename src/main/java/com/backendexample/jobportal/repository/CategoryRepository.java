// CategoryRepository.java
package com.backendexample.jobportal.repository;
import com.backendexample.jobportal.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {}