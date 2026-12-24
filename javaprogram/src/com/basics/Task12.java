package com.basics;

public class Task12 {

	public static void main(String[] args) {
		byte itemCount = 5;
		double itemPrice = 120.98;
		int discount = 10;
		char grade = 'A';
		double finalBill;

		double exactDiscount = discount;
		double subtotal = itemCount * itemPrice;
		finalBill = (subtotal - (subtotal * exactDiscount / 100));
		int roundedBill = (int) finalBill;
		int gradeCode = (int) grade ; 
		
		System.out.println(exactDiscount);
		System.out.println(subtotal);
		System.out.println(finalBill);
		System.out.println(roundedBill);
		System.out.println(gradeCode);

	}
}
