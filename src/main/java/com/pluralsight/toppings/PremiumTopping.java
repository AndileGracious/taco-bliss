package com.pluralsight.toppings;

import com.pluralsight.Topping;

import java.math.BigDecimal;

public abstract class PremiumTopping extends Topping {
    private boolean extra;

    public PremiumTopping(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    public boolean isExtra() {
        return extra;
    }

    public BigDecimal getPrice(String size){
        return new BigDecimal("0.00");
    }

    @Override
    public String toString() {
        return super.toString() + (extra? "extra": "");
    }
}
