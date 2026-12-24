package com.basics;
import java.math.*;
public class Task14 {

	public static void main(String[] args) {
		 BigInteger b1 = new BigInteger("1000");
		 BigInteger b2 = new BigInteger("2000"); 
		 
		 BigDecimal d1 = new BigDecimal ("1000000");
		 BigDecimal d2 = new BigDecimal ("211");

		 System.out.println(b1.add(b2));
		 System.out.println(b1.subtract(b2));
		 System.out.println(b1.multiply(b2));
		 System.out.println(b1.divide(b2));
		 
		 System.out.println(d1.add(d2));
		 System.out.println(d1.subtract(d2));
		 System.out.println(d1.multiply(d2));
		 System.out.println(d1.divide(d2));
	}
	

}
