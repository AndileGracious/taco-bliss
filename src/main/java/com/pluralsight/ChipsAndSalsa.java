package com.pluralsight;

import java.math.BigDecimal;

public class ChipsAndSalsa extends MenuItem{

    private String salsaType;

    public ChipsAndSalsa(String salsaType) {
        this.salsaType = salsaType;
    }

    public String getSalsaType() {
        return salsaType;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("1.50");
        return price;
    }

    @Override
    public String getDescription() {
        return "Chips and Salsa- " + salsaType;
    }
}
