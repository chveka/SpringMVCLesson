package org.example.controller;

import org.example.customObjectMapper.ProductOrderObjectMapper;
import org.example.entity.ProductOrder;
import org.example.service.ProductOrderService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@Validated
public class ProductOrderController {

    private final ProductOrderService orderService;

    public ProductOrderController(ProductOrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getOrderById(@PathVariable Long id) {
        Optional<ProductOrder> order = orderService.getOrderById(id);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(ProductOrderObjectMapper.toJson(order.orElse(null)));
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody String orderJson) {
        ProductOrder order = ProductOrderObjectMapper.fromJson(orderJson);
        ProductOrder savedOrder = orderService.createOrder(order);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(ProductOrderObjectMapper.toJson(savedOrder));
    }
}