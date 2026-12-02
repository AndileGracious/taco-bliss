package com.pluralsight;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReceiptWriter {

    private List<Order> orders = new ArrayList<>();

    public void saveReceipt (Order order) {
        orders.add(order);

        try {

            FileWriter fileWriter = new FileWriter("receipts.txt", true);
            fileWriter.write("Taco Bliss Receipt\n");
            fileWriter.write(order.toString() + "\n");
            fileWriter.write("Total: " + order.getTotal() + "\n");
            fileWriter.close();

        } catch (IOException e) {
            System.out.println("Could not save receipt");
        }
    }
    }