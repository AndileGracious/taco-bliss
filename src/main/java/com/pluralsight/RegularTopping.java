package com.pluralsight;

import java.math.BigDecimal;

public class RegularTopping extends Topping{

    public RegularTopping(String name) {
        super(name);
    }
    public BigDecimal getPrice(String size){
        return new BigDecimal("0.00");
    }
}
