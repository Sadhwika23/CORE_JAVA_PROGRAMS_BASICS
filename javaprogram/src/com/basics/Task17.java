package com.basics;

public class Task17 {
	//method with parameters with return type
	 static int add( int a , int b) {
		return a+b;
	}
	 
	 //method without parameters without return type
	 static void subtract() {	
		 int a = 15;
		 int b = 11;
		System.out.println(a-b); 
	 }
	 
	 // method with parameters without return type
	 static void multiply (int a ,int b) {
		 int multiply = a*b;
		 System.out.println(multiply);
	 }
	 
	 //method without parameters with return type 
	 static int division() {
		 int a = 200;
		 int b = 100;
		 int division = a/b;
		 return division;
	 }
		
	
	public static void main(String[] args) {
		int result = add(10,20);
		System.out.println(result);
		subtract();
		multiply(10,20);
		int div= division();
		System.out.println(div);
		
	}
}
