package com.pluralsight;

import java.math.BigDecimal;

public abstract class PremiumTopping extends Topping{
    private boolean extra;

    public PremiumTopping(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    public boolean isExtra() {
        return extra;
    }

    public BigDecimal getPrice(String size){
        return null;
    }

    @Override
    public String toString() {
        return "PremiumTopping{" +
                "extra=" + extra +
                '}';
    }
}
