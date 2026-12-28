package com.basics;

import java.util.Scanner;

//2. Take an amount in INR and a target currency code ("USD", "EUR", "GBP", "JPY"), 
//then print the converted amount.
public class Task27 {

	public static void main(String[] args) {
		Scanner sc  = new  Scanner(System.in); 
		System.out.println("Enter Amount in INR");
		double amount = sc.nextDouble();
		
		System.out.println("Choose one : USD, EUR, GBP, JPY");
		String s = sc.next().toLowerCase();
				
		switch(s) {
		case "usd" ->{
			double usd = amount / 83.50 ;
			System.out.println(usd);
		}
		
		case "eur" ->{
			double eur = amount / 90.20;
			System.out.println(eur);
		}
		case "gbp" ->{
			double gbp = amount / 105.80;
			System.out.println(gbp);
		}
		
		case "jpy" ->{
			double jpy = amount /0.55;
			System.out.println(jpy);
		}
		default -> System.out.println("Invalid");
		
		}
sc.close();
	}

}
