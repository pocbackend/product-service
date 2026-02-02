package com.company.consumer;

import com.company.event.OrderCreatedEvent;
import com.company.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderEventConsumer {

    private final ProductService productService;

    @KafkaListener(topics = "order-created", groupId = "product-group")
    public void consume(OrderCreatedEvent event) {
        productService.reduceStock(event.getProductId(), event.getQuantity());
        System.out.println("Order event received: " + event);

    }
}
