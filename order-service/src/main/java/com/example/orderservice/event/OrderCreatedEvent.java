package com.example.orderservice.event;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderCreatedEvent {

    private Long orderId;

    private String customerEmail;

    private String productName;

    private Integer quantity;

    private BigDecimal totalPrice;
}