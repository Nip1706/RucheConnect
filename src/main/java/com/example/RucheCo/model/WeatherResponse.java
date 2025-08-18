package com.example.RucheCo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponse {
    @JsonProperty("current")
    private Current current;
    public Current getCurrent() { return current; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Current {
        @JsonProperty("temp_c")
        private Double tempC;
        @JsonProperty("humidity")
        private Integer humidity;
        public Double getTempC() { return tempC; }
        public Integer getHumidity() { return humidity; }
    }
}
