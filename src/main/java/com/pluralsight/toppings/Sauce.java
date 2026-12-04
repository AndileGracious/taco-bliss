package com.pluralsight.toppings;

import com.pluralsight.Topping;

import java.math.BigDecimal;

public class Sauce extends Topping {

    public Sauce(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(String size) {
        return new BigDecimal("0.00");
    }
}
