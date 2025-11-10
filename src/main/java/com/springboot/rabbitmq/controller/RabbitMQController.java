package com.springboot.rabbitmq.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.rabbitmq.service.MessageProducer;

@RestController
@RequestMapping("/api/v1")
public class RabbitMQController 
{
	@Autowired
	private MessageProducer producer;
	
	@GetMapping("/publish")
	public ResponseEntity<String> sendMessage(@RequestParam("message") String message)
	{
		producer.sendMessage(message);
		return ResponseEntity.ok("Message Send to RabbitMQ...");
	}

}
