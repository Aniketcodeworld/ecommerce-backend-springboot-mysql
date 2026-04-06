package com.backendexample.jobportal.service;

import com.backendexample.jobportal.model.Product;
import com.backendexample.jobportal.repository.CategoryRepository;
import com.backendexample.jobportal.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    public List<Product> getAllProducts() { return productRepo.findAll(); }

    public Product getById(Long id) {
        return productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> search(String keyword) {
        return productRepo.findByNameContainingIgnoreCase(keyword);
    }

    // ADMIN operations
    public Product addProduct(Product product) { return productRepo.save(product); }

    public Product updateProduct(Long id, Product updated) {
        Product p = getById(id);
        p.setName(updated.getName());
        p.setDescription(updated.getDescription());
        p.setPrice(updated.getPrice());
        p.setStock(updated.getStock());
        p.setImageUrl(updated.getImageUrl());
        p.setCategory(updated.getCategory());
        return productRepo.save(p);
    }

    public void deleteProduct(Long id) { productRepo.deleteById(id); }
}