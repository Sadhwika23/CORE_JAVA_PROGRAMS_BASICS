package com.basics;

public class Task17_2 {
	
		 static void add( int a , int b) {
			int add = a+b;
			sub(add ,20 );
			System.out.println(add);
		}
		 
		 static void sub( int a , int b) {
			 int sub = a - b ;
			 multiply(sub , 10);
			 System.out.println(sub);
			 
		 }
		 
		 static void multiply( int a , int b) {
			 int multiply = a - b ;
			 division(multiply , 10);
			 System.out.println(multiply); 
		 }
		 
		 static void division( int a , int b) {
			 int division = a - b ;
			 System.out.println(division);
			 
		 }
		 
		 
	public static void main(String[] args) {
		add(10,20);

	}

}
