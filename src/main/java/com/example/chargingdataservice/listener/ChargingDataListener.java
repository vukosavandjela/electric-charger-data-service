package com.example.chargingdataservice.listener;

import com.example.chargingdataservice.model.ElectricCharger;
import com.example.chargingdataservice.service.ElectricChargerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ChargingDataListener {

    private final ObjectMapper objectMapper;
    private final ElectricChargerService chargerService;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public ChargingDataListener(ElectricChargerService chargerService) {
        this.chargerService = chargerService;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    @RabbitListener(queues = "charging.data.queue")
    public void receive(String json) {
        try {
            ElectricCharger charger = objectMapper.readValue(json, ElectricCharger.class);
            chargerService.save(charger);
            System.out.println("✅ Sačuvano punjenje: " + charger.getDeviceId());
            messagingTemplate.convertAndSend("/topic/charging-data", List.of(charger));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
