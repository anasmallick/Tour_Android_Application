package com.shshzain.tour_test_1;

import android.os.AsyncTask;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class FetchWeatherTask extends AsyncTask<Void, Void, String> {
    @Override
    protected String doInBackground(Void... voids) {
        try {

            String apiKey = "b79d90e0c958c0814547358bf3d5df53";
            String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q=London&appid=" + apiKey;

            URL url = new URL(apiUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            connection.disconnect();

            return response.toString();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    protected void onPostExecute(String result) {
        if (result != null) {

            Gson gson = new Gson();
            WeatherData weatherData = gson.fromJson(result, WeatherData.class);

            String cityName = weatherData.getName();
            String temperature = weatherData.getMain().getTemperature();
            String weatherDescription = weatherData.getWeather().get(0).getDescription();

        } else {
            // Handle any error scenarios
        }
    }
}
