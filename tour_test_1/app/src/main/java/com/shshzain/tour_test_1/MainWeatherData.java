package com.shshzain.tour_test_1;

import com.google.gson.annotations.SerializedName;

public class MainWeatherData {
    @SerializedName("temp")
    private String temperature;

    public String getTemperature() {
        return temperature;
    }
}
