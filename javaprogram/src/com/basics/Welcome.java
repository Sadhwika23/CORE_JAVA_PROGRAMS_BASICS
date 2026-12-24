package com.basics;

public class Welcome {
	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("helloWorld");
		Class.forName("com.mysql.cj.jdbc.Driver");
		Class.forName("java.lang.String");
		Class.forName("java.lang.System");
		System.out.println("helloWorld end");
	}

}
