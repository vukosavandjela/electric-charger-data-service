package com.example.chargingdataservice.Controller;

import com.example.chargingdataservice.model.ElectricCharger;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebSocketChargerController {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketChargerController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // npr. kada punjač promeni stanje, ovo šalješ:
    public void sendChargerUpdate(ElectricCharger charger) {
        messagingTemplate.convertAndSend("/topic/chargers", charger);
    }
}
