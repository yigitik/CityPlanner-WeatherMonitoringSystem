package com.example.decorator;

import com.example.model.City;

public abstract class CityVisitDecorator implements CityVisit {

    protected final CityVisit inner;

    protected CityVisitDecorator(CityVisit inner) {
        this.inner = inner;
    }

    @Override
    public double cost() {
        return inner.cost();
    }

    @Override
    public double durationHours() {
        return inner.durationHours();
    }

    @Override
    public String description() {
        return inner.description();
    }

    @Override
    public City getCity() {
        return inner.getCity();
    }
}
