package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {

        System.out.println("Hello! Welcome to our Taco Bliss. Please select an option: ");
        System.out.println("1 - New Order");
        System.out.println("0 - Exit the Application");

        Scanner myScanner = new Scanner(System.in);
        String choice = myScanner.nextLine();

    }
}
