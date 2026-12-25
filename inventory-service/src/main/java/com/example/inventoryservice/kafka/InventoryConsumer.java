package com.example.inventoryservice.kafka;

import com.example.inventoryservice.event.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryConsumer {

    @KafkaListener(
            topics = "order-events",
            groupId = "inventory-group"
    )
    public void consume(OrderCreatedEvent event) {

        System.out.println("================================");
        System.out.println("INVENTORY SERVICE: NHẬN ĐƠN HÀNG");
        System.out.println("Mã đơn hàng: " + event.getOrderId());
        System.out.println("Sản phẩm: " + event.getProductName());
        System.out.println("Số lượng cần trừ: " + event.getQuantity());

        System.out.println(">>> Đã xử lý trừ kho thành công!");
        System.out.println("================================");
    }
}