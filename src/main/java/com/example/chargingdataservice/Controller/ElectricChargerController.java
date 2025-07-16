package com.example.chargingdataservice.Controller;

import com.example.chargingdataservice.dto.ElectricChargerDTO;
import com.example.chargingdataservice.dto.HourlyConsumptionDTO;
import com.example.chargingdataservice.mapper.ElectricChargerDTOMapper;
import com.example.chargingdataservice.model.ElectricCharger;
import com.example.chargingdataservice.service.ElectricChargerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/chargers")
public class ElectricChargerController {

    @Autowired
    private ElectricChargerService electricChargerService;

    @GetMapping
    public List<ElectricChargerDTO> getAllChargers() {
        return electricChargerService.getLatestStatesPerDevice();
    }

    @GetMapping("/hourly-energy/{deviceId}")
    public ResponseEntity<List<HourlyConsumptionDTO>> getHourlyEnergyConsumption(
            @PathVariable String deviceId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<HourlyConsumptionDTO> data = electricChargerService.getHourlyEnergyConsumption(deviceId, date);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/{deviceId}")
    public ResponseEntity<ElectricChargerDTO> getByDeviceId(@PathVariable String deviceId) {
        ElectricChargerDTO charger = electricChargerService.getByDeviceId(deviceId);
        return ResponseEntity.ok(charger);
    }

}
