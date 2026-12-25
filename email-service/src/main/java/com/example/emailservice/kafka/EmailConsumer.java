package com.example.emailservice.kafka;

import com.example.emailservice.event.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmailConsumer {

    @KafkaListener(
            topics = "order-events",
            groupId = "email-group"
    )
    public void consume(OrderCreatedEvent event) {

        System.out.println("================================");
        System.out.println("EMAIL SERVICE: NHẬN ĐƠN HÀNG MỚI");
        System.out.println("Gửi email đến: " + event.getCustomerEmail());
        System.out.println("Mã đơn hàng: " + event.getOrderId());
        System.out.println("Sản phẩm: " + event.getProductName());
        System.out.println("Số lượng: " + event.getQuantity());
        System.out.println("Tổng tiền: " + event.getTotalPrice());
        System.out.println(">>> Gửi email xác nhận thành công!");
        System.out.println("================================");
    }
}
