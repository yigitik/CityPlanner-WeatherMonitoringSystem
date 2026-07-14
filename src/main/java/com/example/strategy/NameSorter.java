package com.example.strategy;

import com.example.model.City;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class NameSorter implements CitySorter {

    @Override
    public void sort(List<City> cities) {
        Collections.sort(cities, Comparator.comparing(City::getName));
    }

    @Override
    public String getName() {
        return "Name";
    }
}
