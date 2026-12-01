package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem>items;

    public Order(){
        this.items = new ArrayList<>();
    }

    public List<MenuItem> getItems() {
        return items;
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

    public String getDescription(){
        return "";
    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                '}';
    }
}
