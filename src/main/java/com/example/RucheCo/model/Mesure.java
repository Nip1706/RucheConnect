package com.example.RucheCo.model;

import java.time.LocalDateTime;

public class Mesure {
    private String id; // Peut être généré par Firebase ou ton backend
    private String rucheId;
    private LocalDateTime timestamp;
    private double temperature;
    private double humidite;
    private boolean couvercleOuvert;

    public Mesure() {
    }

    public Mesure(String id, String rucheId, LocalDateTime timestamp, double temperature, double humidite, boolean couvercleOuvert) {
        this.id = id;
        this.rucheId = rucheId;
        this.timestamp = timestamp;
        this.temperature = temperature;
        this.humidite = humidite;
        this.couvercleOuvert = couvercleOuvert;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRucheId() {
        return rucheId;
    }

    public void setRucheId(String rucheId) {
        this.rucheId = rucheId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getHumidite() {
        return humidite;
    }

    public void setHumidite(double humidite) {
        this.humidite = humidite;
    }

    public boolean isCouvercleOuvert() {
        return couvercleOuvert;
    }

    public void setCouvercleOuvert(boolean couvercleOuvert) {
        this.couvercleOuvert = couvercleOuvert;
    }
}