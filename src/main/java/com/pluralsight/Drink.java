package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends MenuItem{

    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
