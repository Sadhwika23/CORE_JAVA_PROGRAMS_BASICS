package com.basics;

public class Task8 {
	
	String name;
	int rollno;
	String batch;

	static void method1() {
	   Task8 t = new Task8();
		t.name = "Sadhwika";
		t.rollno = 12194;
		t.batch = "B81";
		
		t.method2();
		
		Task8 t1 = new Task8();
		t1.name = "Sathwika";
		t1.rollno = 12195;
		t1.batch = "B81";
		
		t1.method2();
	}

	void method2() {
		System.out.println("NAME:" + name);
		System.out.println("ROLLNO: " +rollno);
		System.out.println("BATCH: " +batch);
	}

	public static void main(String[] args) {
		method1();
	}

}
