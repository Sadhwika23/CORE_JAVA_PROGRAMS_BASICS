package com.basics;
//Create a Product class with productName and price. 
//Inside the parameterized constructor and print the data by using display() method

public class Task21 {
	String productName;
	double price;
	
	Task21(String productName ,double price){
		this.productName = productName;
		this.price = price;
		
	}
	
	//copy constructor 
	Task21(Task21 t1){
		this.productName = t1.productName;
		this.price = t1.price;
	}
	
	
	public static void main(String[] args) {
		Task21 t = new Task21("Laptop" , 60000.00);
		t.display();
		
		Task21 t1 = new Task21(t);
		t1.display();
		
	}
	
	void display() {
		System.out.println("ProductName: " +productName);
		System.out.println("price : "+price);
	}

}
