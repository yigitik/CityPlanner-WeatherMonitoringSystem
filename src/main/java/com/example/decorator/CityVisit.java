package com.example.decorator;

import com.example.model.City;

public interface CityVisit {
    double cost();
    double durationHours();
    String description();
    City getCity();
}
