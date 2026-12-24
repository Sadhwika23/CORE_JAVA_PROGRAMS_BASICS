package com.basics;

public class Task15_2 {
	static void Division ( int priceOfPencil , int AccountBalance) {
		System.out.println("Total pencils he buy: " +(AccountBalance / priceOfPencil ));
	}
	
	static void modules (int priceOfPencil , int AccountBalance) {
		 System.out.println("Balanced Amount : " +(AccountBalance % priceOfPencil ));
	}
	public static void main(String[] args) {
		Division(7,100);
		modules(7,100);
	}

}
