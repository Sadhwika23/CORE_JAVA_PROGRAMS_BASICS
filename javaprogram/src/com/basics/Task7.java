package com.basics;

public class Task7 {
	
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
	}
	
	void welcome() {
		System.out.println("method called");
		Task7 t4 = new Task7();
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Task7 t1 = new Task7();
		Task7 t2 = new Task7();
		Task7 t3 = new Task7();
		
		t1 = null ;
		t3 = t2;
		
		new Task7().welcome();
		System.gc();

	}

}
