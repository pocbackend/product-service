package com.company.event;

import lombok.Data;

@Data
public class OrderCreatedEvent {

    private Long orderId;
    private Long productId;
    private int quantity;
    private String userName;

}
