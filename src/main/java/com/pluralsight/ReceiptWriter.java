package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class ReceiptWriter {

    private List<Order> orders = new ArrayList<>();

    public void saveReceipt (Order order){
        orders.add(order);
    }
}
