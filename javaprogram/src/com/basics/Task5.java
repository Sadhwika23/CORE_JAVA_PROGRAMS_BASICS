package com.basics;

public class Task5 {

	static void method1() {
		System.out.println("static method1");
		method2();
	}

	static void method2() {
		System.out.println("static method2");
	}

	void method3() {
		System.out.println("Hello");
		method4();
	}

	void method4() {
		System.out.println("Hii");
		method1();
	}

	void main(String[] args) {
		method3();
	}

}
