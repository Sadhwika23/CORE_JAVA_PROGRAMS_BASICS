package com.basics;

public class Task9 {
	static int AccountNumber = 101 ;
	
	//int AccountNumber;
	String HolderName;
	String MobileNumber;
	String IFSCCode;
	double Balance;

	static void details() {
		Task9 t = new Task9();
		System.out.println("USER 1");
		t.AccountNumber = ++AccountNumber;
		t.HolderName = "Sadhwika";
		t.MobileNumber = "9876532142";
		t.IFSCCode = "HDFC0980768";
		t.Balance = 100.00;
		t.method1();
		
		
		Task9 t1 = new Task9();
		System.out.println();
		System.out.println("USER 2");
		t1.AccountNumber = ++AccountNumber ;
		t1.HolderName = "Sathwika";
		t1.MobileNumber = "9834582142";
		t1.IFSCCode = "HDFC0912308";
		t1.Balance = 1000.00;
		t1.method1();
		

	}

	void method1() {
		System.out.println("Accountnumber: " + AccountNumber);
		System.out.println("HolderName: " +HolderName);
		System.out.println("MobileNumber:" +MobileNumber);
		System.out.println("IFSCCode: "+IFSCCode);
		System.out.println("Balance: "+Balance);
	}

	public static void main(String[] args) {
		details();
		

	}

}
