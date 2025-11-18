package com.shreyas.restaurantSystem.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.shreyas.restaurantSystem.config.RabbitMQConfig;
import com.shreyas.restaurantSystem.service.KitchenService;

import java.util.Map;

@Component
public class OrderListener {

    private final KitchenService kitchenService;

    public OrderListener(KitchenService kitchenService) {
        this.kitchenService = kitchenService;
    }

    @RabbitListener(queues = RabbitMQConfig.ORDER_QUEUE)
    public void processOrder(Map<String, Object> order) {
        System.out.println("Kitchen received order: " + order);
        int token = (int) order.get("token");
        kitchenService.updateStatus(token, "PREPARING");

        // Simulate preparation
        new Thread(() -> {
            try {
                Thread.sleep(5000);
                kitchenService.updateStatus(token, "READY");
                System.out.println("Order " + token + " is READY!");
            } catch (InterruptedException ignored) {}
        }).start();
    }
}