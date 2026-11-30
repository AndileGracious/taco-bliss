package com.pluralsight;

import java.math.BigDecimal;

public class ChipsAndSalsa extends MenuItem{

    private String salsaType;

    public ChipsAndSalsa(String salsaType) {
        this.salsaType = salsaType;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
