package com.example.weathernotifier.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Map;

/**
 * WeatherService — fetches live weather data using OpenWeatherMap API.
 */
@Service
public class WeatherService {

    private static final Logger logger = LoggerFactory.getLogger(WeatherService.class);

    // Replace with your actual OpenWeatherMap API key
    private static final String API_KEY = "YOUR_API_KEY";

    public Map<String, Object> getWeather(String city) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = String.format(
                "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric",
                city, API_KEY
            );

            Map<String, Object> responseMap = restTemplate.getForObject(url, Map.class);

            if (responseMap != null && responseMap.containsKey("main")) {
                @SuppressWarnings("unchecked")
                Map<String, Object> main = (Map<String, Object>) responseMap.get("main");
                return main;
            } else {
                logger.warn("No 'main' section found in weather API response for city: {}", city);
                return Collections.emptyMap();
            }

        } catch (RestClientException e) {
            logger.error("Error occurred while fetching weather data for city: {}", city, e);
            return Collections.emptyMap();
        }
    }
}
