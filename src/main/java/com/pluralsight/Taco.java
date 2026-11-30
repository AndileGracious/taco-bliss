package com.pluralsight;

import java.math.BigDecimal;
import java.util.List;

public class Taco {
    private String shellType;
    private String size;
    private boolean covered;
    private List<Topping> toppings;

    public Taco(String shellType, String size, boolean covered) {
        this.shellType = shellType;
        this.size = size;
        this.covered = covered;
    }

    public BigDecimal getPrice(){
        return null;
    }
    public void addTopping(Topping topping){
        toppings.add(topping);
    }
}
