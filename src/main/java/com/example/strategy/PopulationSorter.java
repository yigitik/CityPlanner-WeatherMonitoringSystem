package com.example.strategy;

import com.example.model.City;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PopulationSorter implements CitySorter {

    @Override
    public void sort(List<City> cities) {
        Collections.sort(cities, Comparator.comparingInt(City::getPopulation));
    }

    @Override
    public String getName() {
        return "Population";
    }
}
