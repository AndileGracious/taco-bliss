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
        BigDecimal total = new BigDecimal("0.00");
        for (MenuItem item : items) {
            total = total.add(item.getPrice());

        }
        return total;
    }

    public void addItem(MenuItem item){
        items.add(item);
    }

    public boolean isEmpty(){
        return items.isEmpty();
    }

    public String getDescription(){
        String description = "";
        for (MenuItem item : items) {
            description = description + item.getDescription() + "\n";

        }
        return description;
    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                '}';
    }
}
