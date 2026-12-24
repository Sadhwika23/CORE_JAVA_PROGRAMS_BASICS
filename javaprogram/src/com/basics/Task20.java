package com.basics;

public class Task20 {
	String brand ;
	String model;
	int year;
	
	
	public Task20(String brand, String model) {
		this(brand,model,2004);
	}
	
	


	public Task20(String brand, String model, int year) {
		this.brand = brand;
		this.model = model;
		this.year = year;
	}




	public static void main(String[] args) {
		//Create a Car class with brand, model, and year.
		//Create a 2-parameter constructor (brand, model) that calls a
		//3-parameter constructor (brand, model, 2026) using the this() keyword
		 Task20 t = new Task20("suzuki" , "BMW");
		 t.display();

	}
	
	void display() {
		System.out.println(brand);
		System.out.println(model);
		System.out.println(year);
	}

}
