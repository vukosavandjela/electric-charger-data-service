package com.example.chargingdataservice.service.impl;

import com.example.chargingdataservice.dto.ElectricChargerDTO;
import com.example.chargingdataservice.dto.HourlyConsumptionDTO;
import com.example.chargingdataservice.mapper.ElectricChargerDTOMapper;
import com.example.chargingdataservice.model.ElectricCharger;
import com.example.chargingdataservice.repository.ElectricChargerRepository;
import com.example.chargingdataservice.service.ElectricChargerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset; // Dodaj import
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ElectricChargerServiceImpl implements ElectricChargerService {

    @Autowired
    private ElectricChargerDTOMapper electricChargerDTOMapper;

    @Autowired
    private ElectricChargerRepository electricChargerRepository;

    public void save(ElectricCharger electricCharger) {
        electricChargerRepository.save(electricCharger);
    }

    public List<ElectricChargerDTO> getAllChargers() {
        return electricChargerDTOMapper.toModelDTOList(electricChargerRepository.findAll());
    }

    public List<ElectricChargerDTO> getLatestStatesPerDevice() {
        return electricChargerDTOMapper.toModelDTOList(electricChargerRepository.findLatestStatesPerDevice());
    }

        public List<HourlyConsumptionDTO> getHourlyEnergyConsumption(String deviceId, LocalDate date) {
            // 1. Definišemo POČETAK I KRAJ DANA U UTC VREMENU
            // LocalDate.atStartOfDay() kreira LocalDateTime za početak dana BEZ VREMENSKE ZONE.
            // .toInstant(ZoneOffset.UTC) ga pretvara u Instant (UTC)
            Instant startOfDay = date.atStartOfDay().toInstant(ZoneOffset.UTC);
            Instant endOfDay = date.plusDays(1).atStartOfDay().toInstant(ZoneOffset.UTC); // Dan poslije u 00:00 UTC

            // **DEBUG KORAK:** Ispišite ove vrijednosti da vidite što šaljete bazi
            System.out.println("Fetching data for device: " + deviceId);
            System.out.println("From (UTC): " + startOfDay);
            System.out.println("To (UTC): " + endOfDay);

            // 2. Dohvaćamo sva očitavanja za specificirani punjač unutar tog dana
            // Ova metoda bi trebala raditi s Instantima u bazi (koji bi trebali biti UTC)
            List<ElectricCharger> chargerReadings = electricChargerRepository.findByDeviceIdAndStartChargingTimeBetween(deviceId, startOfDay, endOfDay);

            // **DEBUG KORAK:** Ispišite dohvaćene podatke i njihove UTC sate
            System.out.println("Number of readings fetched: " + chargerReadings.size());
            chargerReadings.forEach(reading ->
                    System.out.println("Reading Instant: " + reading.getStartChargingTime() +
                            " (UTC Hour: " + LocalDateTime.ofInstant(reading.getStartChargingTime(), ZoneOffset.UTC).getHour() + ")")
            );

            // 3. Grupišemo očitavanja po satu i sumiramo energiju
            Map<Integer, Double> hourlyEnergyMap = chargerReadings.stream()
                    .filter(c -> c.getCurrentA() > 0 && c.getVoltageV() > 0)
                    .collect(Collectors.groupingBy(
                            // KLJUČNO: Uvijek koristite ZoneOffset.UTC kada dobijate sat iz Instanta
                            reading -> LocalDateTime.ofInstant(reading.getStartChargingTime(), ZoneOffset.UTC).getHour(),
                            Collectors.summingDouble(reading -> {
                                double powerKW = (reading.getVoltageV() * reading.getCurrentA()) / 1000.0;
                                double energyKWh = powerKW * (5.0 / 60.0);
                                return energyKWh;
                            })
                    ));

            // **DEBUG KORAK:** Ispišite mapu s izračunatim satima
            System.out.println("Calculated hourly energy map: " + hourlyEnergyMap);


            // 4. Popunjavamo listu za svih 24 sata, čak i ako nema potrošnje
            List<HourlyConsumptionDTO> result = new ArrayList<>();
            for (int i = 0; i < 24; i++) {
                result.add(new HourlyConsumptionDTO(i, hourlyEnergyMap.getOrDefault(i, 0.0)));
            }

            // Sortiramo po satu radi urednog prikaza
            result.sort(Comparator.comparingInt(HourlyConsumptionDTO::getHour));

            return result;
        }

    public ElectricChargerDTO getByDeviceId(String deviceId) {
        ElectricCharger charger = electricChargerRepository.findTopByDeviceIdOrderByIdDesc(deviceId);
        return electricChargerDTOMapper.fromModeltoDTO(charger);
    }



}

