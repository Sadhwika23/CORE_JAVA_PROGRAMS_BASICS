package com.basics;

public class Task10 {
	
	 protected void  finalize () throws Throwable{
		System.out.println("finalize method called");
	}
	
	Task10 sum;
	
	public static void main(String[] args) {
		Task10 t1 = new Task10();
		Task10 t2 = new Task10();
		System.out.println(t1); // com.basics.Task10@1dbd16a6
		System.out.println(t2); //com.basics.Task10@7ad041f3
		
		t1.sum = t2;
		t2 = t1;
		
		t1 = null;
	
		System.gc();
		System.out.println(t1);
		System.out.println(t2);
		
		

	}

}
