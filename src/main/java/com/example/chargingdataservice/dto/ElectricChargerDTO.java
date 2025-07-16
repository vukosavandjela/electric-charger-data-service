package com.example.chargingdataservice.dto;

import com.example.chargingdataservice.model.ElectricCharger;

import java.time.Instant;
import java.util.List;

public class ElectricChargerDTO {
    private String deviceId;
    private String type;
    private Double maxPowerKw;
    private String startChargingTime;
    private String endChargingTime;
    private String status;
    private double currentA;
    private double voltageV;
    private List<String> connectorTypes;


    public ElectricChargerDTO() {}

    public ElectricChargerDTO(String deviceId, String startChargingTime, String endChargingTime, double currentA, String status, double voltageV, double maxPowerKw, String type, List<String> connectorTypes) {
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

  /*  public ElectricChargerDTO(ElectricCharger electricCharger){
        this.deviceId = electricCharger.getDeviceId();
        this.startChargingTime = electricCharger.getStartChargingTime();
        this.endChargingTime = electricCharger.getEndChargingTime();
        this.currentA = electricCharger.getCurrentA();
        this.status = electricCharger.getStatus();
        this.voltageV = electricCharger.getVoltageV();
        this.type = electricCharger.getType();
        this.maxPowerKw = electricCharger.getMaxPowerKw();
        this.connectorTypes = electricCharger.getConnectorTypes();
    }*/

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public String getDeviceId() {
        return deviceId;
    }

    public String getStatus() {
        return status;
    }

    public double getCurrentA() {
        return currentA;
    }

    public double getVoltageV() {
        return voltageV;
    }

    public void setEndChargingTime(String endChargingTime) {
        this.endChargingTime = endChargingTime;
    }

    public String getStartChargingTime() {
        return startChargingTime;
    }

    public void setStartChargingTime(String startChargingTime) {
        this.startChargingTime = startChargingTime;
    }

    public String getEndChargingTime() {
        return endChargingTime;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCurrentA(double currentA) {
        this.currentA = currentA;
    }

    public void setVoltageV(double voltageV) {
        this.voltageV = voltageV;
    }

    @Override
    public String toString() {
        return "ElectricCharger{" +
                "deviceId='" + deviceId + '\'' +
                ", type='" + type + '\'' +
                ", maxPowerKw=" + maxPowerKw +
                ", startChargingTime=" + startChargingTime +
                ", endChargingTime=" + endChargingTime +
                ", status=" + status +
                ", currentA=" + currentA +
                ", voltageV=" + voltageV +
                ", connectorTypes=" + connectorTypes +
                '}';
    }
}
