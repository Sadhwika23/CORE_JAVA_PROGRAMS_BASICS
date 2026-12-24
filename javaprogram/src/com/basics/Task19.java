package com.basics;

public class Task19 {
//1. Create a Book class with instance variables title (String) and price (double). 
//Write a parameterized constructor where the parameter names are identical to the
//instance variable names, and write a display()method to print the book details.
	
	String title;
	double price;
	
	Task19(String title , double price){
		this.title = title;
		this.price = price;
	}
	public static void main(String[] args) {
		Task19 t = new Task19("Stranger Things" , 1000);
		t.display();

	}
	void display() {
		System.out.println("Title of the book : "+title);
		System.out.println("Price :" +price);
	}

}
