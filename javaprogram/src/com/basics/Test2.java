package com.basics;

public class Test2 {

	{
		System.out.println("instance block");
	}

	static {
		Test2 t = new Test2();
		System.out.println("static block");
		Test2 t1 = new Test2();

	}

	public static void main(String[] args) {
		System.out.println("main method");
		Test2 t = new Test2();
	}
}
