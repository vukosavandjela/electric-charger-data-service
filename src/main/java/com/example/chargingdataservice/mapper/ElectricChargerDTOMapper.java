package com.example.chargingdataservice.mapper;

import com.example.chargingdataservice.dto.ElectricChargerDTO;
import com.example.chargingdataservice.model.ElectricCharger;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ElectricChargerDTOMapper {

    private final ModelMapper modelMapper;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    @Autowired
    public ElectricChargerDTOMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public ElectricChargerDTO fromModeltoDTO(ElectricCharger model) {
        ElectricChargerDTO dto = new ElectricChargerDTO();

        dto.setDeviceId(model.getDeviceId());
        dto.setStatus(model.getStatus());
        dto.setCurrentA(model.getCurrentA());
        dto.setVoltageV(model.getVoltageV());
        dto.setType(model.getType());
        dto.setMaxPowerKw(model.getMaxPowerKw());
        dto.setConnectorTypes(model.getConnectorTypes());

        if (model.getStartChargingTime() != null) {
            dto.setStartChargingTime(LocalDateTime.ofInstant(model.getStartChargingTime(), ZoneId.systemDefault()).format(FORMATTER));
        }

        if (model.getEndChargingTime() != null) {
            dto.setEndChargingTime(LocalDateTime.ofInstant(model.getEndChargingTime(), ZoneId.systemDefault()).format(FORMATTER));
        }

        return dto;
    }

    public List<ElectricChargerDTO> toModelDTOList(List<ElectricCharger> electricChargers) {
        return electricChargers.stream()
                .map(this::fromModeltoDTO)
                .collect(Collectors.toList());
    }

}
