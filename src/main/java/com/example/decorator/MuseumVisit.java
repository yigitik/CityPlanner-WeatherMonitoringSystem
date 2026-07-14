package com.example.decorator;

public class MuseumVisit extends CityVisitDecorator {

    public MuseumVisit(CityVisit inner) {
        super(inner);
    }

    @Override
    public double cost() {
        return inner.cost() + 15;
    }

    @Override
    public double durationHours() {
        return inner.durationHours() + 2;
    }

    @Override
    public String description() {
        return inner.description() + ", museum";
    }
}
