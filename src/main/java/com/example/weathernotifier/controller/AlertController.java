package com.example.weathernotifier.controller;

import com.example.weathernotifier.entity.WeatherAlert;
import com.example.weathernotifier.service.WeatherAlertService;
import com.example.weathernotifier.service.WeatherAlertService;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AlertController {
    
    private final WeatherAlertService service;
    
    @Autowired
    public AlertController(WeatherAlertService service) {
        this.service = service;
    }
    
    // Display main page with all alerts
    @GetMapping("/")
    public String index(@NonNull Model model) {
        model.addAttribute("alerts", service.getAllAlerts());
        model.addAttribute("newAlert", new WeatherAlert());
        return "index";
    }
    
    // Create new alert
    @PostMapping("/alerts")
    public String createAlert(@ModelAttribute @NonNull WeatherAlert alert, 
                             @NonNull RedirectAttributes redirectAttributes) {
        try {
            WeatherAlert created = service.createAlert(alert);
            if (created != null) {
                redirectAttributes.addFlashAttribute("message", 
                    "Alert created successfully for " + alert.getCity());
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Failed to create alert: " + e.getMessage());
        }
        return "redirect:/";
    }
    
    // Toggle alert enabled/disabled
    @PostMapping("/alerts/{id}/toggle")
    public String toggleAlert(@PathVariable @NonNull Long id, 
                             @NonNull RedirectAttributes redirectAttributes) {
        try {
            WeatherAlert alert = service.toggleAlert(id);
            if (alert != null) {
                String status = Boolean.TRUE.equals(alert.getEnabled()) ? "enabled" : "disabled";
                redirectAttributes.addFlashAttribute("message", 
                    "Alert " + status + " successfully");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Failed to toggle alert: " + e.getMessage());
        }
        return "redirect:/";
    }
    
    // Edit alert
    @PostMapping("/alerts/{id}/edit")
    public String updateAlert(@PathVariable @NonNull Long id, 
                             @ModelAttribute @NonNull WeatherAlert alertDetails, 
                             @NonNull RedirectAttributes redirectAttributes) {
        try {
            WeatherAlert updated = service.updateAlert(id, alertDetails);
            if (updated != null) {
                redirectAttributes.addFlashAttribute("message", 
                    "Alert updated successfully");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Failed to update alert: " + e.getMessage());
        }
        return "redirect:/";
    }
    
    // Delete alert
    @PostMapping("/alerts/{id}/delete")
    public String deleteAlert(@PathVariable @NonNull Long id, 
                             @NonNull RedirectAttributes redirectAttributes) {
        try {
            service.deleteAlert(id);
            redirectAttributes.addFlashAttribute("message", 
                "Alert deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", 
                "Failed to delete alert: " + e.getMessage());
        }
        return "redirect:/";
    }
}