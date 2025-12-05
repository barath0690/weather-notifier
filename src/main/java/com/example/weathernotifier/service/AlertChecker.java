package com.example.weathernotifier.service;

import com.example.weathernotifier.entity.WeatherAlert;
import com.example.weathernotifier.repository.WeatherAlertRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class AlertChecker {

    private final WeatherService weatherService;
    private final WeatherAlertRepository repo;

    public AlertChecker(WeatherService weatherService, WeatherAlertRepository repo) {
        this.weatherService = weatherService;
        this.repo = repo;
    }

    @Scheduled(fixedRate = 3600000) // runs every hour
    public void checkAlerts() {
        List<WeatherAlert> alerts = repo.findByEnabledTrue();

        for (WeatherAlert alert : alerts) {
            try {
                // Correct method call
                Map<String, Object> data = weatherService.getWeather(alert.getCity());

                if (data != null && data.containsKey("temp")) {
                    double temp = Double.parseDouble(data.get("temp").toString());

                    if (temp > alert.getThresholdTempC()) {
                        System.out.println("⚠️ Alert! Temperature in " + alert.getCity()
                                + " is above threshold: " + alert.getThresholdTempC() + "°C (Current: " + temp + "°C)");
                    }
                } else {
                    System.out.println("No temperature data available for " + alert.getCity());
                }

            } catch (Exception e) {
                System.err.println("Error checking alert for " + alert.getCity() + ": " + e.getMessage());
            }
        }
    }
}


