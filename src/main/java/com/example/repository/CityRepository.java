package com.example.repository;

import com.example.model.City;
import com.example.model.WeatherState;
import com.google.gson.*;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CityRepository {

    private static final CityRepository INSTANCE = new CityRepository();
    private final List<City> cities = new ArrayList<>();

    private CityRepository() {
        loadCities();
    }

    public static CityRepository getInstance() {
        return INSTANCE;
    }

    private void loadCities() {
    try (Reader reader = new InputStreamReader(
            CityRepository.class.getResourceAsStream("/cities.json"), "UTF-8")) {

        JsonArray arr = JsonParser.parseReader(reader).getAsJsonArray();
        for (JsonElement el : arr) {
            JsonObject obj = el.getAsJsonObject();
            String name = obj.get("name").getAsString();
            int population = obj.get("population").getAsInt();
            double area = obj.get("area").getAsDouble();
            double temperature = obj.has("temperature") ? obj.get("temperature").getAsDouble() : 0.0;

            // weather alanı JSON'da farklı anahtarlarla gelebilir
            String weatherStr = null;
            if (obj.has("weather")) {
                weatherStr = obj.get("weather").getAsString();
            } else if (obj.has("currentWeatherState")) {
                weatherStr = obj.get("currentWeatherState").getAsString();
            }
            WeatherState weather = weatherStr != null
                    ? WeatherState.valueOf(weatherStr)
                    : WeatherState.SUNNY;  // varsayılan

            cities.add(new City(name, population, area, temperature, weather));
        }
        } catch (Exception e) {
            throw new RuntimeException("Cannot load cities.json", e);
        }
    }


    public List<City> getCities() {
        return Collections.unmodifiableList(cities);
    }
}