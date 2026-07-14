package com.example.strategy;

import com.example.model.City;

import java.util.List;

public interface CitySorter {
    void sort(List<City> cities);
    String getName();
}
