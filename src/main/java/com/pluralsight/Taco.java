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
        return null;
    }

    @Override
    public String toString() {
        return (shellType  + "|" + size + "|" + covered + "|" + toppings);
    }

    @Override
    public String getDescription() {
        return "";
    }
}
