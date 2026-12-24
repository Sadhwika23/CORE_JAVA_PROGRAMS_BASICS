package com.basics;

public class Task4 {

	static {
		Task3 t = new Task3();
		method1();
		method2();
		t.method3();
		t.method4();
	}

	static void method1() {
		System.out.println("static method1");
	}

	static void method2() {
		System.out.println("static method2");
	}

	void method3() {
		System.out.println("Hello");
	}

	void method4() {
		System.out.println("Hii");
	}

	public static void main(String[] args) {
		System.out.println("TASK ENDED");
	}

}
