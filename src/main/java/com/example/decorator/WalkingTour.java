package com.example.decorator;

/**
 * Adds a guided walking tour covering historical neighbourhoods.
 */
public class WalkingTour extends CityVisitDecorator {

    public WalkingTour(CityVisit inner) {
        super(inner);
    }

    @Override
    public double cost() {
        return inner.cost() + 10;   // mostly tips
    }

    @Override
    public double durationHours() {
        return inner.durationHours() + 2.5;
    }

    @Override
    public String description() {
        return inner.description() + ", walking tour";
    }
}