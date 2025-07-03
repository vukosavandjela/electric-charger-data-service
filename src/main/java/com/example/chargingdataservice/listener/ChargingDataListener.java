package com.example.chargingdataservice.listener;

import com.example.chargingdataservice.model.ElectricCharger;
import com.example.chargingdataservice.service.ElectricChargerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ChargingDataListener {

    private final ObjectMapper objectMapper;
    private final ElectricChargerService chargerService;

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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
