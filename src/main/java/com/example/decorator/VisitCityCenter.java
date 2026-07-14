package com.example.decorator;

/**
 * Adds city center visit.
 */
public class VisitCityCenter extends CityVisitDecorator {

    public VisitCityCenter(CityVisit inner) {
        super(inner);
    }

    @Override
    public double cost() {
        return inner.cost() + 25;   // ticket price
    }

    @Override
    public double durationHours() {
        return inner.durationHours() + 2.0;
    }

    @Override
    public String description() {
        return inner.description() + ", visit city center";
    }
}