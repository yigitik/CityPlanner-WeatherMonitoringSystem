package com.example.decorator;

/**
 * Adds a shopping mall to the base visit.
 */
public class ShoppingMallVisit extends CityVisitDecorator {

    public ShoppingMallVisit(CityVisit inner) {
        super(inner);
    }

    @Override
    public double cost() {
        return inner.cost() + 35;   // average price of shopping mall
    }

    @Override
    public double durationHours() {
        return inner.durationHours() + 1.5;
    }

    @Override
    public String description() {
        return inner.description() + ", shopping mall";
    }
}