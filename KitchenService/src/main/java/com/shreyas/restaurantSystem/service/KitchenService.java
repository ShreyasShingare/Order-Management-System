package com.shreyas.restaurantSystem.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class KitchenService {
    private final Map<Integer, String> kitchenOrders = new HashMap<>();

    public synchronized void updateStatus(int token, String status) {
        kitchenOrders.put(token, status);
    }

    public synchronized Map<Integer, String> getAllStatuses() {
        return new HashMap<>(kitchenOrders);
    }

    public synchronized String getStatus(int token) {
        return kitchenOrders.getOrDefault(token, "Invalid token");
    }
}
