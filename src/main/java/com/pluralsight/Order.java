package com.pluralsight;

import java.math.BigDecimal;
import java.util.List;

public class Order {
    private List<MenuItem>items;

    public Order(List<MenuItem> items) {
        this.items = items;
    }

    public BigDecimal getTotal(){
        return null;
    }

    public void addItem(MenuItem item){
        items.add(item);
    }

    public boolean isEmpty(){
        return false;
    }
}
