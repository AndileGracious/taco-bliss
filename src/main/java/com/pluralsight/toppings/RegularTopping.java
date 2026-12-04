package com.pluralsight.toppings;

import com.pluralsight.Topping;

import java.math.BigDecimal;

public class RegularTopping extends Topping {

    public RegularTopping(String name) {
        super(name);
    }
    public BigDecimal getPrice(String size){
        return new BigDecimal("0.00");
    }
}
