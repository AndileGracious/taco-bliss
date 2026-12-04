package com.pluralsight;

import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.RegularTopping;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {
// HOME SCREEN
// Used Scanner method to prompt the user for input(Choice)
// Use the if statement have each choice run differently
// Created order variable, place it on top of all methods so that everything I build below can call on the same order
// Created a while loop with a boolean keepRunning = true
// While keep running is true, the loop keeps running to show Home screen and takes the user to the order screen
// When keep running becomes false, the loop stops and exits the application


        System.out.println("Hello! Welcome to our Taco Bliss. Please select an option: ");
        Scanner myScanner = new Scanner(System.in);
        Order order = new Order();
        boolean keepRunning = true;
        while (keepRunning) {
            System.out.println("1- New Order");
            System.out.println("0- Exit");
            String choice = myScanner.nextLine();

            if (choice.equals("0")) {
                System.out.println("You have exited the Application");
                keepRunning = false;

            }
// ORDER SCREEN
//Continue with the while loop to loop through order screen as long as keepOrdering = true
//Create ArrayList for meat and cheese to hold many kinds
//Create a new while loop that will keep bringing meat and cheese options all over again as long as response to extra is yes
//Use a for each loop to go through the toppings list, one by one and add to the taco the one picked
// Use for each loop to add meat and cheese to the taco. For each loop makes it possible to loop through every option to add extra

            if (choice.equals("1")) {
                boolean keepOrdering = true;
                System.out.println("Going to order Screen");

                while (keepOrdering) {

                    System.out.println("Please build your order by selecting the choices below:");
                    System.out.println("1 - Add Taco");
                    System.out.println("2 - Add Drink");
                    System.out.println("3 - Add ChipsAndSalsa");
                    System.out.println("4 - Checkout");
                    System.out.println("0 - Cancel Order");
                    String orderChoice = myScanner.nextLine();

                 if (orderChoice.equalsIgnoreCase("0")) {
                     System.out.println("You have canceled your order and will be returning to the home screen");
                     keepOrdering = false;
                 }


                    if (orderChoice.equals("1")) {
                        System.out.println("Select your shell:\n" +
                                "corn\n" +
                                "flour\n" +
                                "hard shell\n" +
                                "bowl\n");
                        String shellChoice = myScanner.nextLine();
                        System.out.println("Select taco size:\n" +
                                " Single\n" +
                                "3- Taco\n" +
                                "Burrito\n");
                        String sizeChoice = myScanner.nextLine();
                        System.out.println("Select meat.\n" +
                                " carne asada\n" +
                                "al pastor\n" +
                                "carnistas\n" +
                                "pollo\n" +
                                "chorizo\n" +
                                "pescado\n");
                        String meatChoice = myScanner.nextLine();
                        System.out.println("Would you like extra meat? Answer with yes or no.");
                        String extraMeat = myScanner.nextLine();

                        ArrayList<String> extraMeats = new ArrayList<>();
                        String extraMeatChoice = "";
                        while (extraMeat.equalsIgnoreCase("yes")) {
                            System.out.println("Select extra meat:\ncarne asada\nal pastor\ncarnitas\npollo\nchorizo\npescado\n");
                            extraMeatChoice = myScanner.nextLine();
                            extraMeats.add(extraMeatChoice);
                            System.out.println("Would you like extra meat? Answer with yes or no.");
                            extraMeat = myScanner.nextLine();
                        }


                        System.out.println("Please select cheese.\n" +
                                "queso fresco\n" +
                                "oaxaca\n" +
                                "cotija\n" +
                                "cheddar\n");
                        String cheeseChoice = myScanner.nextLine();
                        System.out.println("Would you like extra cheese? Answer with yes or no.");
                        String extraCheese = myScanner.nextLine();
                        ArrayList<String> extraCheeses = new ArrayList<>();
                        String extraCheeseChoice = "";
                        while (extraCheese.equalsIgnoreCase("yes")) {
                            System.out.println("Select extra cheese.\nqueso fresco\noaxaca\ncotija\ncheddar\n");
                            extraCheeseChoice = myScanner.nextLine();
                            extraCheeses.add(extraCheeseChoice);
                            System.out.println("Would you like extra cheese? Answer yes or no.");
                            extraCheese = myScanner.nextLine();
                        }

                        System.out.println("Please select the regular toppings for your taco:\n" +
                                "lettuce\n" +
                                "cilantro\n" +
                                "onions\n" +
                                "tomatoes\n" +
                                "jalapenos\n" +
                                "radishes\n" +
                                "pico de gallo\n" +
                                "guacamole\n" +
                                "corn\n" +
                                "lime wedges\n");
                        String toppingsChoice = myScanner.nextLine();
                        System.out.println("Please select any sauces you want:\n" +
                                "salsa verde\n" +
                                "salsa roja\n" +
                                "chipotle\n" +
                                "habanero\n" +
                                "diablo\n");
                        String sauceChoice = myScanner.nextLine();
                        System.out.println("Would you like the taco/burrito covered in salsa and queso? Please answer with yes or no.");
                        String coveredChoice = myScanner.nextLine();

                        Taco taco = new Taco(shellChoice, sizeChoice, coveredChoice.equalsIgnoreCase("yes"));
                        taco.addTopping(new Meat(meatChoice, false));
                        for (String meat : extraMeats) {
                            taco.addTopping(new Meat(meat, true));

                        }
                        taco.addTopping(new Cheese(cheeseChoice, false));
                        for (String cheese : extraCheeses) {
                            taco.addTopping(new Cheese(cheese, true));

                        }

                        taco.addTopping(new RegularTopping(sauceChoice));
                        taco.addTopping(new RegularTopping(toppingsChoice));

                        order.addItem(taco);


                    } else if (orderChoice.equalsIgnoreCase("2")) {
                        System.out.println("Please select the drink size:\n" +
                                "Small\n" +
                                "Medium\n" +
                                "Large\n");
                        String drinkChoice = myScanner.nextLine();
                        System.out.println("Please select drink type:\n " +
                                "cola\n" +
                                "lemonade\n" +
                                "iced tea\n" +
                                "water\n");
                        String drinkType = myScanner.nextLine();
                        Drink drink = new Drink(drinkChoice, drinkType);
                        order.addItem(drink);


                    } else if (orderChoice.equalsIgnoreCase("3")) {
                        System.out.println("Please select the type of salsa you want:\n" +
                                "mild salsa\n" +
                                "medium salsa\n" +
                                "hot salsa\n");
                        String salsaChoice = myScanner.nextLine();
                        ChipsAndSalsa chips = new ChipsAndSalsa(salsaChoice);
                        order.addItem(chips);


                    } else if (orderChoice.equalsIgnoreCase("4")) {
                        if (order.getDescription().isEmpty()) {
                            System.out.println("Oops, we cannot checkout an empty order!");
                        }
                        if (!order.getDescription().isEmpty()) {
                            System.out.println("Taco Bliss Recept");
                            System.out.println(order.getDescription());
                            System.out.println("Total: " + order.getTotal());
                            ReceiptWriter receiptWriter = new ReceiptWriter();
                            receiptWriter.saveReceipt(order);
                            keepOrdering = false;


                        }

                    }


                    }
                }

            }
        }
    }
