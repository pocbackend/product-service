package com.company.consumer;

import com.company.entity.ProcessedEvent;
import com.company.entity.Product;
import com.company.event.OrderCreatedEvent;
import com.company.repository.ProcessedEventRepository;
import com.company.repository.ProductRepository;
import com.company.service.ProductService;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class OrderEventConsumer {

    private final ProductService productService;
    private final ProductRepository productRepository;
    private final ProcessedEventRepository processedEventRepository;

    @KafkaListener(topics = "order-created", groupId = "product-group")
    @Transactional
    public void consume(OrderCreatedEvent event) {

        System.out.println("OrderCreatedEvent::"+ event);

        if (processedEventRepository.existsById(event.getEventId())) {
            System.out.println("Duplicate event ignored: " + event.getEventId());
            return;
        }
        // 2️⃣ Business logic

        // 2️⃣ Business logic
        Product product = productRepository
                .findById(event.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setStock(product.getStock() - event.getQuantity());
        productRepository.save(product);

        // 3️⃣ Mark event as processed
        processedEventRepository.save(
                new ProcessedEvent(event.getEventId())
        );

        System.out.println("Processed event: " + event.getEventId());

    }
}
