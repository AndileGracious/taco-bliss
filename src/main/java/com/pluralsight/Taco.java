package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Taco extends MenuItem {
    private String shellType;
    private String size;
    private boolean covered;
    private List<Topping> toppings;

    public Taco(String shellType, String size, boolean covered) {
        this.shellType = shellType;
        this.size = size;
        this.covered = covered;
        this.toppings = new ArrayList<>();
    }

    public String getShellType() {
        return shellType;
    }

    public String getSize() {
        return size;
    }

    public boolean isCovered() {
        return covered;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("0");
        if (size.equalsIgnoreCase("Single")){
            price = new BigDecimal("3.50");
            BigDecimal   meatPrice = new BigDecimal("1.00");
           BigDecimal extraMeatPrice = new BigDecimal("0.50");
           BigDecimal cheesePrice = new BigDecimal("0.75");
           BigDecimal extraCheesePrice = new BigDecimal("0.30");

        } else if (size.equalsIgnoreCase("3-Taco")) {
            price = new BigDecimal("9.00");
            BigDecimal meatPrice = new BigDecimal("2.00");
            BigDecimal extraMeatPrice = new BigDecimal("1.00");
            BigDecimal cheesePrice = new BigDecimal("1.50");
            BigDecimal extraCheesePrice = new BigDecimal("0.60");
        }

           else if (size.equalsIgnoreCase("Burrito")) {
                price = new BigDecimal("8.50");
                BigDecimal   meatPrice = new BigDecimal("3.00");
                BigDecimal extraMeatPrice = new BigDecimal("1.50");
                BigDecimal cheesePrice = new BigDecimal("2.25");
                BigDecimal extraCheesePrice = new BigDecimal("0.90");



        }
        return price;
    }

    @Override
    public String toString() {
        return (shellType  + "|" + size + "|" + covered + "|" + toppings);
    }

    @Override
    public String getDescription() {
        return shellType + " " + size + "taco" + toppings;
    }
}
