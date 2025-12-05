
   // WeatherAlert.java
package com.example.weathernotifier.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather_alert")
public class WeatherAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String city;

    @Column(name = "threshold_temp_c")
    private double thresholdTempC;

    private boolean enabled;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // Getters & setters
}
