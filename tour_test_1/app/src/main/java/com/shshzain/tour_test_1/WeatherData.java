package com.shshzain.tour_test_1;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class WeatherData {
    @SerializedName("name")
    private String name;

    @SerializedName("main")
    private MainWeatherData main;

    @SerializedName("weather")
    private List<Weather> weather;

    public String getName() {
        return name;
    }

    public MainWeatherData getMain() {
        return main;
    }

    public List<Weather> getWeather() {
        return weather;
    }
}
