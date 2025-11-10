package com.springboot.rabbitmq.service;

import org.slf4j.Logger;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class MessageProducer 
{
	@Value("${rabbitmq.exchange.name}")
	private String exchange;
	
	@Value("{rabbitmq.routing.key}")
	private String routingKey;
	
	private RabbitTemplate template;
	
	private Logger log;

	public MessageProducer(RabbitTemplate template) 
	{
		super();
		this.template = template;
	}
	
	public void sendMessage(String message)
	{
		log.info(String.format("Message Send -> %s", message));
		template.convertAndSend(message, message, message);
	}
	
	

}
