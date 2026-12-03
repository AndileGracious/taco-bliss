package com.pluralsight;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    private List<Order> orders = new ArrayList<>();

    public void saveReceipt (Order order) {
        orders.add(order);

        try {

            File receiptsFolder = new File("receipts");
            receiptsFolder.mkdirs();
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
            String fileName = now.format(formatter) + ".txt";
            FileWriter fileWriter = new FileWriter("receipts/" + fileName);


            fileWriter.write("Taco Bliss Receipt\n");
            fileWriter.write(order.getDescription() + "\n");
            fileWriter.write("Total: " + order.getTotal() + "\n");
            fileWriter.close();

        } catch (IOException e) {
            System.out.println("Could not save receipt");
        }
    }
    }