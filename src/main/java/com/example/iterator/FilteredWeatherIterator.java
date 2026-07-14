package com.example.iterator;

import com.example.model.City;
import com.example.model.WeatherState;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class FilteredWeatherIterator implements WeatherIterator {

    private final Iterator<City> wrapped;
    private final WeatherState desired;
    private City nextMatch;

    public FilteredWeatherIterator(Iterator<City> wrapped, WeatherState desired) {
        this.wrapped = wrapped;
        this.desired = desired;
        advance();
    }

    private void advance() {
        nextMatch = null;
        while (wrapped.hasNext()) {
            City c = wrapped.next();
            if (c.getWeather() == desired) {
                nextMatch = c;
                break;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return nextMatch != null;
    }

    @Override
    public City next() {
        if (nextMatch == null) throw new NoSuchElementException();
        City current = nextMatch;
        advance();
        return current;
    }
}
