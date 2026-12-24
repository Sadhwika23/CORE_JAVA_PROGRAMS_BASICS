package com.basics;

public class Task16 {
	
	long bankBalance = 500000000;
	int Mobileprice = 15000;
	float gstPercentage = 18.5F;
	double discountPercentage = 12.5;
	
	// Calculate the GST amount and discount amount on the mobile phone price.
	double GstAmount = (Mobileprice * gstPercentage) / 100 ;
	double DiscountAmount = (Mobileprice) *(discountPercentage/100 );
	
	//Calculate and display the final price after applying the discount and adding GST.

	double finalMobilePrice = Mobileprice + GstAmount - DiscountAmount;
	
	 void main(String[] args) { 
		 System.out.println(finalMobilePrice);
	}

}
