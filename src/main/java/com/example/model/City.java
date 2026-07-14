package com.example.model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class City {
    private final String name;
    private final int population;
    private final double area;
    private double temperature;
    private WeatherState weather;

    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public City(String name, int population, double area, double temperature, WeatherState weather) {
        this.name = name;
        this.population = population;
        this.area = area;
        this.temperature = temperature;
        this.weather = weather;
    }

    public String getName() {
        return name;
    }

    public int getPopulation() {
        return population;
    }

    public double getArea() {
        return area;
    }

    public WeatherState getWeather() {
        return weather;
    }

    public void setWeather(WeatherState newWeather) {
        WeatherState old = this.weather;
        this.weather = newWeather;
        pcs.firePropertyChange("weather", old, newWeather);
    }

    public void addPropertyChangeListener(PropertyChangeListener l) {
        pcs.addPropertyChangeListener(l);
    }

    public void removePropertyChangeListener(PropertyChangeListener l) {
        pcs.removePropertyChangeListener(l);
    }

    

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        double old = this.temperature;
        this.temperature = temperature;
        pcs.firePropertyChange("temperature", old, temperature);
    }

    public String toString() {
        return name + " (" + weather + ")";
    }
}