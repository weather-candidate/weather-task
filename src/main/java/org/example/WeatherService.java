package org.example;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Random;

public class WeatherService {
    private final String apiKey;
    private final Random random = new Random();

    public WeatherService(String apiKey) {
        this.apiKey = apiKey;
    }
    public Double getTemperatureForCity(String city) throws Exception {
        // Sleep randomly between 500–1500 ms
        Thread.sleep(500 + random.nextInt(1000));
        String encodedCity = URLEncoder.encode(city, "UTF-8");
        String url = String.format(
                "http://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric",
                encodedCity, apiKey
        );



        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("GET");

        int status = conn.getResponseCode();

        if (status == 429) {
            System.err.println("Rate limit exceeded. Skipping: " + city);
            throw new RuntimeException("Rate limit hit");
        }

        if (status != 200) {
            System.err.println("Failed to get weather for city: " + city + " (status " + status + ")");
            throw new RuntimeException("Bad response from weather API");
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder json = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            json.append(line);
        }

        JSONObject jsonObject = new JSONObject(json.toString());
        double temp = jsonObject.getJSONObject("main").getDouble("temp");

        return temp;
    }
}

