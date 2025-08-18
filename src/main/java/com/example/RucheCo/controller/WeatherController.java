package com.example.RucheCo.controller;

import com.example.RucheCo.model.WeatherResponse;
import com.example.RucheCo.service.WeatherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class WeatherController {
    private final WeatherService service;
    public WeatherController(WeatherService service) { this.service = service; }

    @GetMapping("/weather")
    public WeatherResponse getWeather(@RequestParam(defaultValue = "Paris") String city) {
        return service.getWeather(city);
    }
}
