package com.parda.service;

import com.parda.model.Product;
import com.parda.repository.ProductRepository;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class ProductService {
    
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostConstruct
    public void initMockData() {
        if (productRepository.count() == 0) {
            productRepository.save(new Product(null, "T-Shirt Minimalista Essência", "PARDÁ", "Linha Terra", "Terracota", "M", 129.90));
            productRepository.save(new Product(null, "Camiseta Grafismos Ancestrais", "PARDÁ", "Linha Raiz", "Areia", "G", 149.90));
        }
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    // Adicione este método dentro da classe ProductService
    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto inválido com ID: " + id));
    }
}