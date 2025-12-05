package com.example.weathernotifier.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class WeatherAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private Double thresholdTempC; // degrees Celsius
    private boolean enabled = true;
    private LocalDateTime createdAt = LocalDateTime.now();

    public WeatherAlert() {}

    public WeatherAlert(String city, Double thresholdTempC) {
        this.city = city;
        this.thresholdTempC = thresholdTempC;
    }

    // getters and setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Double getThresholdTempC() { return thresholdTempC; }
    public void setThresholdTempC(Double thresholdTempC) { this.thresholdTempC = thresholdTempC; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
