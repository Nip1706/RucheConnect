package com.example.RucheCo.service;

import com.example.RucheCo.model.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    @Value("${weatherapi.key}")
    private String apiKey;
    @Value("${weatherapi.url}")
    private String apiUrl;

    public WeatherResponse getWeather(String city) {
        String url = String.format("%s?key=%s&q=%s&aqi=no", apiUrl, apiKey, city);
        return new RestTemplate().getForObject(url, WeatherResponse.class);
    }
}
