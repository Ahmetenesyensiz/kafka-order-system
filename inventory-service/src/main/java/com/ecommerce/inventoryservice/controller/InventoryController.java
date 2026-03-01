package com.ecommerce.inventoryservice.controller;

import com.ecommerce.inventoryservice.entity.Product;
import com.ecommerce.inventoryservice.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Tag(name = "Inventory Controller", description = "Inventory management endpoints")
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping
    @Operation(summary = "Get all products", description = "Retrieves all products from inventory")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = inventoryService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{productCode}")
    @Operation(summary = "Get product by code", description = "Retrieves a specific product by its code")
    public ResponseEntity<Product> getProductByCode(@PathVariable String productCode) {
        Product product = inventoryService.getProductByCode(productCode);
        return ResponseEntity.ok(product);
    }

    @PostMapping
    @Operation(summary = "Add new product", description = "Adds a new product to inventory")
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product savedProduct = inventoryService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }
}
