package org.example;
import org.json.JSONArray;
import org.json.JSONObject;

import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static List<String> fetchAndValidateCities() throws Exception {
//        String rawJson = "{ \"cities\": [ " +
//                "{\"name\":\"Tokyo\",\"rank\":1}," +
//                "{\"name\":\"Delhi\",\"rank\":1}," +
//                "{\"name\":\"Shanghai\",\"rank\":2}," +
//                "{\"name\":\"S\\u00e3o Paulo\",\"rank\":3}," +
//                "{\"name\":\"Mumbai\",\"rank\":1}," +
//                "{\"name\":\"Beijing\",\"rank\":5}," +
//                "{\"name\":\"Mexico City\",\"rank\":-1}," +
//                "{\"name\":\"Osaka\",\"rank\":1}," +
//                "{\"name\":\"Cairo\",\"rank\":12}," +
//                "{\"name\":\"New York City\",\"rank\":1}" +
//                " ], \"some_junk\": \"blablabla\" }";
//
//        JSONObject root = new JSONObject(rawJson);
//        JSONArray citiesArray = root.getJSONArray("cities");
        String url = "http://weather-automation-checkpoint-task.westeurope.cloudapp.azure.com:3000/cities";
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("GET");


        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder json = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            json.append(line);
        }
        reader.close();

        JSONArray citiesArray = new JSONArray(json.toString());
        Set<String> uniqueCities = new HashSet<>();
        List<String> validCities = new ArrayList<>();

        for (int i = 0; i < citiesArray.length(); i++) {
            JSONObject cityObj = citiesArray.getJSONObject(i);  // 🔁 במקום getString
            String cityName = cityObj.getString("name").trim();
            if (!cityName.isEmpty() && uniqueCities.add(cityName)) {
                validCities.add(cityName);
            }
        }

        return validCities;
    }
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>();
        try {
            cities = fetchAndValidateCities();
        } catch (Exception e) {
            System.err.println("Error fetching cities: " + e.getMessage());
            return;
        }

        if (cities.isEmpty()) {
            System.out.println("No valid cities found.");
            return;
        }
//        for(String city : cities) {
//            System.out.println("Valid city: " + city);
//        }
        // 2. יצירת WeatherService עם מפתח API (אפשר להכניס ישירות אם אין חיבור)
        String apiKey = "5abc828db62c2d79d0fd9f96e98059c6";  // ← שימי את המפתח שלך פה
        WeatherService weatherService = new WeatherService(apiKey);

        // 3. ריצה על כל עיר והדפסת הטמפרטורה
        for (String city : cities) {
            try {
                Double temp = weatherService.getTemperatureForCity(city);
                System.out.printf("%-15s : %.2f°C%n", city, temp);
            } catch (Exception e) {
                System.err.println("Error fetching weather for " + city + ": " + e.getMessage());
            }
        }



    }
}