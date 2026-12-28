package com.basics;

import java.util.Scanner;

public class CaseStudy {

	public static void main(String[] args) {
		        int price;
		        double totalBill = 0;
		        String yn = "Y";
		        String billDetails = "";

		        Scanner sc = new Scanner(System.in);

		        System.out.println("Enter Name:");
		        String name = sc.next();

		        do {

		            System.out.println("===== FOOD CATEGORIES =====");
		            System.out.println("1. Vegetarian");
		            System.out.println("2. Non-Vegetarian");
		            System.out.println("3. Exit");

		            int choice = sc.nextInt();

		            switch (choice) {

		            case 1 -> {

		                String vyn = "Y";

		                do {

		                    System.out.println("===== VEGETARIAN MENU =====");
		                    System.out.println("1. Veg Manchuria - Rs.120");
		                    System.out.println("2. Paneer Biryani - Rs.250");
		                    System.out.println("3. Veg Fried Rice - Rs.150");

		                    System.out.println("Enter Item Choice:");
		                    int itemChoice = sc.nextInt();

		                    String itemName = "";
		                    price = 0;

		                    switch (itemChoice) {

		                    case 1 -> {
		                        itemName = "Veg Manchuria";
		                        price = 120;
		                    }

		                    case 2 -> {
		                        itemName = "Paneer Biryani";
		                        price = 250;
		                    }

		                    case 3 -> {
		                        itemName = "Veg Fried Rice";
		                        price = 150;
		                    }

		                    default -> System.out.println("Invalid Menu Option");
		                    }

		                    if (price > 0) {

		                        System.out.println("Enter Quantity:");
		                        int quantity = sc.nextInt();

		                        if (quantity <= 0) {
		                            System.out.println("Invalid Quantity");
		                        } else {

		                            int itemTotal = price * quantity;
		                            totalBill = totalBill + itemTotal;

		                            billDetails = billDetails + itemName
		                                    + "       " + quantity
		                                    + "       Rs." + itemTotal + "\n";

		                            System.out.println("Item Total: Rs." + itemTotal);
		                        }
		                    }

		                    System.out.println("Do You Want To Continue With Vegetarian Menu? Y/N");
		                    vyn = sc.next();

		                } while (vyn.equalsIgnoreCase("Y"));
		            }

		            case 2 -> {

		                String nvyn = "Y";

		                do {

		                    System.out.println("===== NON-VEGETARIAN MENU =====");
		                    System.out.println("1. Chicken Biryani - Rs.250");
		                    System.out.println("2. Chicken Fried Rice - Rs.180");
		                    System.out.println("3. Fish Meals - Rs.220");

		                    System.out.println("Enter Item Choice:");
		                    int itemChoice = sc.nextInt();

		                    String itemName = "";
		                    price = 0;

		                    switch (itemChoice) {

		                    case 1 -> {
		                        itemName = "Chicken Biryani";
		                        price = 250;
		                    }

		                    case 2 -> {
		                        itemName = "Chicken Fried Rice";
		                        price = 180;
		                    }

		                    case 3 -> {
		                        itemName = "Fish Meals";
		                        price = 220;
		                    }

		                    default -> System.out.println("Invalid Menu Option");
		                    }

		                    if (price > 0) {

		                        System.out.println("Enter Quantity:");
		                        int quantity = sc.nextInt();

		                        if (quantity <= 0) {
		                            System.out.println("Invalid Quantity");
		                        } else {

		                            int itemTotal = price * quantity;
		                            totalBill = totalBill + itemTotal;

		                            billDetails = billDetails + itemName
		                                    + "       " + quantity
		                                    + "       Rs." + itemTotal + "\n";

		                            System.out.println("Item Total: Rs." + itemTotal);
		                        }
		                    }

		                    System.out.println("Do You Want To Continue With Non-Vegetarian Menu? Y/N");
		                    nvyn = sc.next();

		                } while (nvyn.equalsIgnoreCase("Y"));
		            }

		            case 3 -> {
		                System.out.println("Thank You For Visiting Our Restaurant!");
		                yn = "N";
		            }

		            default -> System.out.println("Invalid Food Category");
		            }

		            if (!yn.equalsIgnoreCase("N")) {
		                System.out.println("Do You Want To Continue With Categories? Y/N");
		                yn = sc.next();
		            }

		        } while (yn.equalsIgnoreCase("Y"));

		        System.out.println("\n========== RESTAURANT BILL ==========");
		        System.out.println("Customer Name: " + name);
		        System.out.println("-------------------------------------");
		        System.out.println("Food Item          Quantity    Amount");
		        System.out.println("-------------------------------------");

		        if (totalBill > 0) {
		            System.out.println(billDetails);
		        } else {
		            System.out.println("No Items Ordered");
		        }

		        System.out.println("-------------------------------------");
		        System.out.println("Grand Total: Rs." + totalBill);
		        System.out.println("========== THANK YOU ==========");

		        sc.close();
		    }
		}
		