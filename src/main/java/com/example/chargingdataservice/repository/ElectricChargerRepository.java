package com.example.chargingdataservice.repository;

import com.example.chargingdataservice.model.ElectricCharger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface ElectricChargerRepository extends JpaRepository<ElectricCharger,Long> {


        @Query(value = "SELECT e.* FROM electric_chargers e INNER JOIN (SELECT device_id, MAX(id) AS max_id FROM electric_chargers GROUP BY device_id) latest  ON e.device_id = latest.device_id AND e.id = latest.max_id", nativeQuery = true)
        List<ElectricCharger> findLatestStatesPerDevice();

        List<ElectricCharger> findByDeviceIdAndStartChargingTimeBetween(String deviceId, Instant start, Instant end);

        ElectricCharger findTopByDeviceIdOrderByIdDesc(String deviceId);
}
