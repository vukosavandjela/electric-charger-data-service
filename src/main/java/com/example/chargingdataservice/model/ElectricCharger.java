package com.example.chargingdataservice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "electric_chargers")
public class ElectricCharger implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // automatski generisan ID
    private Long id;

    @Column(nullable = false)
    private String deviceId;

   // @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Europe/Belgrade")
    private Instant startChargingTime;

    //@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Europe/Belgrade")
    private Instant endChargingTime;
    private String status;
    private double currentA;
    private double voltageV;
    private Double maxPowerKw;

    @ElementCollection // <-- OVA anotacija je ključna!
    @CollectionTable(name = "charger_connectors", joinColumns = @JoinColumn(name = "charger_id_fk"))
    @Column(name = "connector_type") // Ime kolone u pomoćnoj tabeli koja će držati string vrednosti
    private List<String> connectorTypes;

    private String type;

    public ElectricCharger() {
        connectorTypes = new ArrayList<>();
    }

    public ElectricCharger(String deviceId, Instant startChargingTime, Instant endChargingTime, double currentA, String status, double voltageV, double maxPowerKw, String type, List<String> connectorTypes) {
        this.deviceId = deviceId;
        this.startChargingTime = startChargingTime;
        this.endChargingTime = endChargingTime;
        this.currentA = currentA;
        this.status = status;
        this.voltageV = voltageV;
        this.type = type;
        this.maxPowerKw = maxPowerKw;
        this.connectorTypes = connectorTypes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public Instant getStartChargingTime() {
        return startChargingTime;
    }

    public void setStartChargingTime(Instant startChargingTime) {
        this.startChargingTime = startChargingTime;
    }

    public Instant getEndChargingTime() {
        return endChargingTime;
    }

    public void setEndChargingTime(Instant endChargingTime) {
        this.endChargingTime = endChargingTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getCurrentA() {
        return currentA;
    }

    public void setCurrentA(double currentA) {
        this.currentA = currentA;
    }

    public double getVoltageV() {
        return voltageV;
    }

    public void setVoltageV(double voltageV) {
        this.voltageV = voltageV;
    }

    public Double getMaxPowerKw() {
        return maxPowerKw;
    }

    public void setMaxPowerKw(Double maxPowerKw) {
        this.maxPowerKw = maxPowerKw;
    }

    public List<String> getConnectorTypes() {
        return connectorTypes;
    }

    public void setConnectorTypes(List<String> connectorTypes) {
        this.connectorTypes = connectorTypes;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "ElectricCharger{" +
                "id=" + id +
                ", deviceId='" + deviceId + '\'' +
                ", startChargingTime=" + startChargingTime +
                ", endChargingTime=" + endChargingTime +
                ", status='" + status + '\'' +
                ", currentA=" + currentA +
                ", voltageV=" + voltageV +
                ", maxPowerKw=" + maxPowerKw +
                ", connectorTypes=" + connectorTypes +
                ", type='" + type + '\'' +
                '}';
    }
}
