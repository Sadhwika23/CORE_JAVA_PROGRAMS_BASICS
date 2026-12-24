package com.basics;

public class ChainingConstructor {
	String title;
	double price;
	String author;
	int rating;
	String description;
	
	
	public ChainingConstructor(String title, double price, String author, int rating, String description) {
		
		this.title = title;
		this.price = price;
		this.author = author;
		this.rating = rating;
		this.description = description;
	}
	
	public ChainingConstructor(String title, double price, String author, int rating) {
		this(title , price , author , rating ,"sadhwika life story");
	}
	
	public ChainingConstructor(String title, double price, String author) {
		
		this(title,price, author,10);
	}
	

	public ChainingConstructor(String title, double price) {
		this(title , price ,"sadhwika");
	}
	
	public ChainingConstructor(String title) {
		this(title , 1000);
	}

	public ChainingConstructor() {
		this("mybook");
	}

	public static void main(String[] args) {
		ChainingConstructor c = new ChainingConstructor();
		c.display();
		
		ChainingConstructor c1 = new ChainingConstructor("xcv");
		c1.display();
		
		ChainingConstructor c2 = new ChainingConstructor("xcv" , 25.00 , "varshitha");
		c2.display();
		}
	
	void display() {
		System.out.println("title: "+title);
		System.out.println("price: "+price);
		System.out.println("author: "+author);
		System.out.println("rating: "+rating);
		System.out.println("description: "+description);
		System.out.println();
		System.out.println();
	}

}
