package com.example.weathernotifier.service;

import com.example.weathernotifier.entity.WeatherAlert;
import com.example.weathernotifier.repository.WeatherAlertRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class WeatherAlertService {

    private final WeatherAlertRepository repo;

    public WeatherAlertService(WeatherAlertRepository repo) {
        this.repo = repo;
    }

    public List<WeatherAlert> getAllAlerts() {
        return repo.findAll();
    }

    public Optional<WeatherAlert> getAlertById(Long id) {
        return repo.findById(id);
    }

    // ✅ Fix 1: Add createAlert() so AlertController can use it
    public WeatherAlert createAlert(WeatherAlert alert) {
        return repo.save(alert);
    }

    public WeatherAlert saveAlert(WeatherAlert alert) {
        return repo.save(alert);
    }

    // ✅ Fix 2: Ensure update uses correct enabled getter
    public WeatherAlert updateAlert(Long id, WeatherAlert updatedAlert) {
        return repo.findById(id).map(alert -> {
            alert.setCity(updatedAlert.getCity());
            alert.setThresholdTempC(updatedAlert.getThresholdTempC());
            alert.setEnabled(updatedAlert.getEnabled()); // changed here
            return repo.save(alert);
        }).orElseThrow(() -> new RuntimeException("Alert not found"));
    }

    // ✅ Fix 3: Add toggleAlert()
    public WeatherAlert toggleAlert(Long id) {
        WeatherAlert alert = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Alert not found"));
        alert.setEnabled(!alert.getEnabled());
        return repo.save(alert);
    }

    public void deleteAlert(Long id) {
        repo.deleteById(id);
    }
}
