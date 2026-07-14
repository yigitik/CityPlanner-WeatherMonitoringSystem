package com.example.observer;

import com.example.model.City;
import com.example.model.WeatherState;
import com.example.repository.CityRepository;

import java.util.List;
import java.util.Random;
import java.util.TimerTask;

public class WeatherProvider extends TimerTask {

    private final List<City> cities = CityRepository.getInstance().getCities();
    private final Random rnd = new Random();

    @Override
    public void run() {
        for (City c : cities) {
            // 30% chance to change weather
            if (rnd.nextDouble() < 0.3) {
                WeatherState[] values = WeatherState.values();
                WeatherState newState = values[rnd.nextInt(values.length)];
                c.setWeather(newState);
                
                // Also update temperature randomly based on weather state
                double baseTemp = getBaseTemperatureForWeather(newState);
                double variation = rnd.nextDouble() * 5.0 - 2.0; // -2 to +3 variation
                c.setTemperature(baseTemp + variation);
            }
        }
    }
    
    private double getBaseTemperatureForWeather(WeatherState state) {
        switch (state) {
            case SUNNY: return 28.0;
            case CLOUDY: return 20.0;
            case RAINY: return 15.0;
            case SNOWY: return 0.0;
            default: return 20.0;
        }
    }
}
