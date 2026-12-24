package com.basics;
//Declare "a = 25, b = 15, c = 10". Using relational and logical operators, 
//check whether "a > b" and "b > c". Display the boolean result

public class Task25 {
	static int a = 10, b = 5, c = 3;
	static int d = a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++;

	
	public static void main(String[] args) {
		int a = 25;
		int b = 15;
		int c= 10;
		
		System.out.println(a>b);
		System.out.println(b>c);
		System.out.println(a>b && b>c); 
		System.out.println(a>b || b>c);
		System.out.println(a>b ^ b>c);
		System.out.println(d);
	
		
		
	}

}
