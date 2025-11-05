package com.shshzain.tour_test_1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import android.os.Bundle;

public class weatherr extends AppCompatActivity {

    TextView textViewCity;

    TextView textViewTemperature;
    TextView textViewDescription;

    EditText search_city;
    Button search_btn;

    public String city_name = "Pakistan";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weatherr);

        search_city = findViewById(R.id.search_city);
        search_btn = findViewById(R.id.search_btn);

        //  String apiKey = "b79d90e0c958c0814547358bf3d5df53";
        //  String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q=London&appid=" + apiKey;


        search_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                city_name = search_city.getText().toString();

                FetchWeatherTask fetchWeatherTask = new FetchWeatherTask();

                fetchWeatherTask.execute();

                textViewCity = findViewById(R.id.textViewCity);
                textViewTemperature = findViewById(R.id.textViewTemperature);
                textViewDescription = findViewById(R.id.textViewDescription);

            }
        });

        FetchWeatherTask fetchWeatherTask = new FetchWeatherTask();

        fetchWeatherTask.execute();

        textViewCity = findViewById(R.id.textViewCity);
        textViewTemperature = findViewById(R.id.textViewTemperature);
        textViewDescription = findViewById(R.id.textViewDescription);

    }

    public class FetchWeatherTask extends AsyncTask<Void, Void, String> {

        @Override
        protected String doInBackground(Void... voids) {
            try {

                String apiKey = "b79d90e0c958c0814547358bf3d5df53";
                String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q=" + city_name + "&appid=" + apiKey;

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

                textViewCity.setText(cityName);
                textViewTemperature.setText(temperature);
                textViewDescription.setText(weatherDescription);

            } else {
                // Handle any error scenarios
            }
        }

    }
}