package com.example.chargingdataservice.dto;

public class HourlyConsumptionDTO {
    private int hour;
    private double energyKWh;

    public HourlyConsumptionDTO(int hour, double energyKWh) {
        this.hour = hour;
        this.energyKWh = energyKWh;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public double getEnergyKWh() {
        return energyKWh;
    }

    public void setEnergyKWh(double energyKWh) {
        this.energyKWh = energyKWh;
    }
}
