package org.example.service;

import org.example.entity.Customer;
import org.example.entity.Product;
import org.example.entity.ProductOrder;
import org.example.repository.CustomerRepository;
import org.example.repository.ProductOrderRepository;
import org.example.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ProductOrderService {

    private final ProductOrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    public ProductOrderService(ProductOrderRepository orderRepository, ProductRepository productRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    public Optional<ProductOrder> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public ProductOrder createOrder(ProductOrder order) {
        Customer customer = customerRepository.findById(order.getCustomer().getCustomerId()).orElseThrow(() -> new RuntimeException("Customer not found"));

        for (Product product : order.getProducts()) {
            Product existingProduct = productRepository.findById(product.getProductId()).orElseThrow(() -> new RuntimeException("Product not found: " + product.getProductId()));

            if (existingProduct.getQuantityInStock() <= 0) {
                throw new RuntimeException("Product out of stock: " + existingProduct.getName());
            }

            existingProduct.setQuantityInStock(existingProduct.getQuantityInStock() - 1);
            productRepository.save(existingProduct);
        }
        order.setOrderDate(LocalDateTime.now());
        order.setCustomer(customer);

        return orderRepository.save(order);
    }
}