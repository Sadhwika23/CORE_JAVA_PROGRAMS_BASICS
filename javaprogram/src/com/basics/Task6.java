package com.basics;

public class Task6 {
	static Task6 t = new Task6();
	
	static {
		System.out.println("s1");
	}
	{
		System.out.println("i1");
	}

	public static void main(String[] args) {
		System.out.println("main method");
	}
	
	{
		System.out.println("i2");
	}

}
