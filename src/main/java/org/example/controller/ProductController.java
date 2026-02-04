package org.example.controller;

import org.example.customObjectMapper.ProductObjectMapper;
import org.example.entity.Product;
import org.example.service.ProductService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@Validated
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<String> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return products.stream()
                .map(ProductObjectMapper::toJson)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getProductById(@PathVariable Long id) {
        Optional<Product> product = productService.getProductById(id);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(ProductObjectMapper.toJson(product.orElse(null)));
    }

    @PostMapping
    public ResponseEntity<String> createProduct(@RequestBody String productJson) {
        Product product = ProductObjectMapper.fromJson(productJson);
        Product savedProduct = productService.createProduct(product);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(ProductObjectMapper.toJson(savedProduct));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id, @RequestBody String productJson) {
        Product product = ProductObjectMapper.fromJson(productJson);
        Product updatedProduct = productService.updateProduct(id, product);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(ProductObjectMapper.toJson(updatedProduct));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().build();
    }
}