package com.example.strategy;

import com.example.model.City;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AreaSorter implements CitySorter {

    @Override
    public void sort(List<City> cities) {
        Collections.sort(cities, Comparator.comparingDouble(City::getArea));
    }

    @Override
    public String getName() {
        return "Area";
    }
}
