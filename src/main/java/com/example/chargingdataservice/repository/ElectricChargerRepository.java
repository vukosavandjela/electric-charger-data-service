package com.example.chargingdataservice.repository;

import com.example.chargingdataservice.model.ElectricCharger;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ElectricChargerRepository extends JpaRepository<ElectricCharger,Long> {
    Optional<ElectricCharger> findByDeviceId(String deviceId);
}
