package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {
// HOME SCREEN
// Used Scanner method to prompt the user for input(Choice)
// Use the if statement to show what will happen next
// Order Screen options included in the choice 1 option


        System.out.println("Hello! Welcome to our Taco Bliss. Please select an option: ");
        System.out.println("1 - New Order");
        System.out.println("0 - Exit the Application");

        Scanner myScanner = new Scanner(System.in);
        Order order = new Order();
        String choice = myScanner.nextLine();

        if (choice.equals("1")){
            System.out.println("Going to Order Screen");
            System.out.println("Please build your order by selecting the choices below:");
            System.out.println("1 - Add Taco");
            System.out.println("2 - Add Drink");
            System.out.println("3 - Add ChipsAndSalsa");
            System.out.println("4 - Checkout");
            System.out.println("0 - Cancel Order");
            String orderChoice = myScanner.nextLine();

            if (orderChoice.equals("1")){
                System.out.println("Select your shell: corn" +
                        "flour" +
                        "hard shell" +
                        "bowl");
        String shellChoice = myScanner.nextLine();
                System.out.println("Select taco size: Single" +
                        "3- Taco" +
                        "Burrito");
        String sizeChoice = myScanner.nextLine();
                System.out.println("Select meat. Select multiple times if you want extra:" +
                        " carne asada" +
                        "al pastor" +
                        "carnistas" +
                        "pollo" +
                        "chorizo" +
                        "pescado");
        String meatChoice = myScanner.nextLine();
                System.out.println("Please select cheese. Select multiple times if you want extra:" +
                        "queso fresco" +
                        "oaxaca" +
                        "cotija" +
                        "cheddar");
        String cheeseChoice = myScanner.nextLine();
                System.out.println("Please select the regular toppings for your taco:" +
                        "lettuce" +
                        "cilantro" +
                        "onions" +
                        "tomatoes" +
                        "jalapenos" +
                        "radishes" +
                        "pico de gallo" +
                        "guacamole" +
                        "corn" +
                        "lime wedges");
        String toppingsChoice = myScanner.nextLine();
                System.out.println("Please select any sauces you want:" +
                        "salsa verde" +
                        "salsa roja" +
                        "chipotle" +
                        "habanero" +
                        "diablo");
        String sauceChoice = myScanner.nextLine();
                System.out.println("Would you like the taco/burrito covered in salsa and queso?");
        String coveredChoice = myScanner.nextLine();

        Taco taco = new Taco(shellChoice, sizeChoice, coveredChoice.equalsIgnoreCase("yes"));
        taco.addTopping(new Meat(meatChoice, false));
        taco.addTopping(new Cheese(cheeseChoice,false));
        taco.addTopping(new RegularTopping(sauceChoice));
        taco.addTopping(new RegularTopping(toppingsChoice));

        order.addItem(taco);



            } else if (orderChoice.equalsIgnoreCase("2")) {
                System.out.println("Please select the drink size:" +
                        "Small" +
                        "Medium" +
                        "Large");
        String drinkChoice = myScanner.nextLine();
                System.out.println("Please select drink type: " +
                        "cola" +
                        "lemonade" +
                        "iced tea" +
                        "water");
        String drinkType = myScanner.nextLine();
        Drink drink = new Drink(drinkChoice, drinkType);
        order.addItem(drink);


            } else if (orderChoice.equalsIgnoreCase("3")) {
                System.out.println("Please select the type of salsa you want:" +
                        "mild salsa" +
                        "medium salsa" +
                        "hot salsa");
        String salsaChoice = myScanner.nextLine();
        ChipsAndSalsa chips = new ChipsAndSalsa(salsaChoice);
        order.addItem(chips);

            } else if (orderChoice.equalsIgnoreCase("4")) {
                if(order.getDescription().isEmpty()){
                    System.out.println("Oops, we cannot checkout an empty order!");
                }
                if(!order.getDescription().isEmpty()){
                    System.out.println("Taco Bliss Recept");
                    System.out.println(order.getDescription());
                    System.out.println("Total: " + order.getTotal());
                    ReceiptWriter receiptWriter = new ReceiptWriter();
                    receiptWriter.saveReceipt(order);
                }
                
            }

        }
        else if (choice.equals("0")){
            System.out.println("You have exited the Application");
        }


    }
}
