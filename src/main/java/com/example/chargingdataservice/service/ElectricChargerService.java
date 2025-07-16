package com.example.chargingdataservice.service;

import com.example.chargingdataservice.dto.ElectricChargerDTO;
import com.example.chargingdataservice.dto.HourlyConsumptionDTO;
import com.example.chargingdataservice.model.ElectricCharger;

import java.time.LocalDate;
import java.util.List;

public interface ElectricChargerService {
    void save(ElectricCharger electricCharger);
    List<ElectricChargerDTO> getAllChargers();
    List<ElectricChargerDTO> getLatestStatesPerDevice();
    List<HourlyConsumptionDTO> getHourlyEnergyConsumption(String deviceId, LocalDate date);
    ElectricChargerDTO getByDeviceId(String deviceId);
}
