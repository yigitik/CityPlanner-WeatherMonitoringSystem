package com.example.decorator;

import com.example.model.City;

public class BasicVisit implements CityVisit {

    private final City city;

    public BasicVisit(City city) {
        this.city = city;
    }

    @Override
    public double cost() {
        return 0; // base cost
    }

    @Override
    public double durationHours() {
        return 0; // base time
    }

    @Override
    public String description() {
        return "Base visit to " + city.getName();
    }

    @Override
    public City getCity() {
        return city;
    }
}
