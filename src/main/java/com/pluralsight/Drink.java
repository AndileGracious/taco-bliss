package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends MenuItem{

    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("0");
        if (size.equalsIgnoreCase("Small")){
            price = new BigDecimal ("2.00");
        }
        else if (size.equalsIgnoreCase("Medium")) {
            price = new BigDecimal("2.50");
        }
        else if (size.equalsIgnoreCase("Large")) {
            price = new BigDecimal("3.00");

        }
        return price;
    }

    @Override
    public String getDescription() {
        return size + "" + flavor + " Drink";
    }
}
