package com.example.chargingdataservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Queue;

@Configuration
public class RabbitMQConfig {
    public static final String CHARGING_QUEUE = "charging.data.queue";

    @Bean
    public Queue chargingQueue() {
        return new Queue(CHARGING_QUEUE, false);
    }
}
