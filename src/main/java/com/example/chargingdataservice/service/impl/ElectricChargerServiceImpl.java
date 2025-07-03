package com.example.chargingdataservice.service.impl;

import com.example.chargingdataservice.model.ElectricCharger;
import com.example.chargingdataservice.repository.ElectricChargerRepository;
import com.example.chargingdataservice.service.ElectricChargerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ElectricChargerServiceImpl implements ElectricChargerService {
    @Autowired
    private ElectricChargerRepository electricChargerRepository;

    public void save(ElectricCharger electricCharger) {
        /*Optional<ElectricCharger> existingCharger =
                electricChargerRepository.findByDeviceId(electricCharger.getDeviceId());

        if (existingCharger.isPresent()) {
            Double existingMaxPower = existingCharger.get().getMaxPowerKw();
            Double newMaxPower = electricCharger.getMaxPowerKw();

            // Ako postoji punjač sa istim deviceId, ali drugačijom snagom, ne upisuj
            if (!existingMaxPower.equals(newMaxPower)) {
                System.out.println("Punjac postoji u bazi.");
                return;  // ili baci izuzetak, ili javi grešku kako ti želiš
            }
        }
*/
        // Nema konflikt, može da se sačuva
        electricChargerRepository.save(electricCharger);
    }

}

