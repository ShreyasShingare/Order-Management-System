package com.shreyas.restaurantSystem.controller;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@EnableScheduling
@RestController
@RequestMapping("/display")
public class DisplayController {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String kitchenUrl = "http://kitchen-service:8081/kitchen/status/all";

//    public static void main(String[] args) {
//        SpringApplication.run(DisplayController.class, args);
//    }
    
    @GetMapping("/hello")
	public String testGet() {
		return "Hello World";
	}

    @Scheduled(fixedRate = 1000) // every 1 second
    public void fetchOrderStatuses() {
        try {
            Map<String, String> statuses = restTemplate.getForObject(kitchenUrl, Map.class);
            System.out.println("=== Order Status Display ===");
            if (statuses != null && !statuses.isEmpty()) {
                statuses.forEach((token, status) -> System.out.println("Token " + String.valueOf(token) + ": " + status));
            	//System.out.println(statuses);
            } else {
                System.out.println("No active orders.");
            }
            System.out.println("==========================\n");
        } catch (Exception e) {
            System.out.println("Unable to fetch statuses (Kitchen may be offline)");
            System.out.println("exception="+e.getMessage());
        }
    }

    @GetMapping
    public String index() {
        return "Display Service is running. Check console for live updates.";
    }
}
