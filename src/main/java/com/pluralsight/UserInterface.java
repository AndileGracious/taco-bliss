package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {

        System.out.println("Hello! Welcome to our Taco Bliss. Please select an option: ");
        System.out.println("1 - New Order");
        System.out.println("0 - Exit the Application");

// Used Scanner method to prompt the user for input(Choice)
// Use the if statement to show what will happen next

        Scanner myScanner = new Scanner(System.in);
        String choice = myScanner.nextLine();

        if (choice.equals("1")){
            System.out.println("Going to Order Screen");
        }
        else if (choice.equals("0")){
            System.out.println("You have exited the Application");
        }

    }
}
