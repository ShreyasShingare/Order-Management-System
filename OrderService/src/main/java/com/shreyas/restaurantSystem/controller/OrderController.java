package com.shreyas.restaurantSystem.controller;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import com.shreyas.restaurantSystem.config.RabbitMQConfig;

import java.util.*;


@RestController
@RequestMapping("/orders")
public class OrderController {


	private Map<Integer, String> orderStatus = new HashMap<>();
	private int nextToken = 1;


	private final RestTemplate restTemplate = new RestTemplate();
	//private final String kitchenUrl = System.getenv().getOrDefault("KITCHEN_SERVICE_URL", "http://localhost:8081");
	private final String kitchenUrl = "http://kitchen-service:8081";

	@GetMapping("/hello")
	public String testGet() {
		return "Hello World";
	}
	
	@Autowired
	private AmqpTemplate amqpTemplate;


	@PostMapping("/createOrder")
	public Map<String, Object> createOrder(@RequestBody Map<String, Object> orderRequest) {
	    int token = nextToken++;
	    Map<String, Object> order = new HashMap<>();
	    order.put("token", token);
	    order.put("item", orderRequest.get("item"));

	    amqpTemplate.convertAndSend(RabbitMQConfig.ORDER_QUEUE, order); //Send message

	    Map<String, Object> response = new HashMap<>();
	    response.put("token", token);
	    response.put("status", "Order received. Please wait.");
	    return response;
	}


	@GetMapping("/{token}")
	public Map<String, String> getStatus(@PathVariable int token) {
		String status = restTemplate.getForObject(kitchenUrl + "/kitchen/status/token/" + token, String.class);
		Map<String, String> result = new HashMap<>();
		result.put("token", String.valueOf(token));
		result.put("status", status);
		return result;
	}
	
//	public Map<Integer, String> getAllStatus(){
//		String status = restTemplate.getForObject(kitchenUrl + "/kitchen/status/all");
//	}
}
