package org.example.customObjectMapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.entity.ProductOrder;

public class ProductOrderObjectMapper {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static String toJson(ProductOrder order) {
        try {
            objectMapper.registerModule(new JavaTimeModule());
            return objectMapper.writeValueAsString(order);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to convert Order to JSON", e);
        }
    }

    public static ProductOrder fromJson(String json) {
        try {
            objectMapper.registerModule(new JavaTimeModule());
            return objectMapper.readValue(json, ProductOrder.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to convert JSON to Order", e);
        }
    }
}
