package com.example.wheatherapp.model;

import java.util.List;

public class WeatherResponse {

    private Main main;
    private Wind wind;
    private List<Weather> weather;

    public Main getMain() {
        return main;
    }

    public Wind getWind() {
        return wind;
    }

    public List<Weather> getWeather() {
        return weather;
    }
}