package com.ecommerce.inventoryservice.service;

import com.ecommerce.inventoryservice.entity.Product;
import com.ecommerce.inventoryservice.exception.InsufficientStockException;
import com.ecommerce.inventoryservice.exception.ResourceNotFoundException;
import com.ecommerce.inventoryservice.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductByCode(String code) {
        return productRepository.findByProductCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with code: " + code));
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public void reduceStock(String productCode, Integer quantity) {
        Product product = productRepository.findByProductCode(productCode)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with code: " + productCode));

        int availableStock = product.getQuantity() - product.getReservedQuantity();
        if (availableStock < quantity) {
            throw new InsufficientStockException("Insufficient stock for product: " + productCode + 
                    ". Available: " + availableStock + ", Requested: " + quantity);
        }

        product.setQuantity(product.getQuantity() - quantity);
        product.setReservedQuantity(product.getReservedQuantity() + quantity);
        productRepository.save(product);

        log.info("Stock reduced for product: {}. New quantity: {}, Reserved: {}", 
                productCode, product.getQuantity(), product.getReservedQuantity());
    }

    @PostConstruct
    public void initializeSampleData() {
        if (productRepository.count() == 0) {
            log.info("Initializing sample product data...");

            List<Product> sampleProducts = List.of(
                    Product.builder()
                            .productCode("LAPTOP-001")
                            .productName("Dell XPS 15 Laptop")
                            .quantity(100)
                            .reservedQuantity(0)
                            .price(new BigDecimal("1299.99"))
                            .build(),
                    Product.builder()
                            .productCode("PHONE-001")
                            .productName("iPhone 15 Pro")
                            .quantity(100)
                            .reservedQuantity(0)
                            .price(new BigDecimal("999.99"))
                            .build(),
                    Product.builder()
                            .productCode("TABLET-001")
                            .productName("iPad Air")
                            .quantity(100)
                            .reservedQuantity(0)
                            .price(new BigDecimal("599.99"))
                            .build(),
                    Product.builder()
                            .productCode("HEADPHONE-001")
                            .productName("Sony WH-1000XM5")
                            .quantity(100)
                            .reservedQuantity(0)
                            .price(new BigDecimal("349.99"))
                            .build(),
                    Product.builder()
                            .productCode("KEYBOARD-001")
                            .productName("Logitech MX Keys")
                            .quantity(100)
                            .reservedQuantity(0)
                            .price(new BigDecimal("99.99"))
                            .build()
            );

            productRepository.saveAll(sampleProducts);
            log.info("Sample product data initialized successfully. Total products: {}", sampleProducts.size());
        }
    }
}
