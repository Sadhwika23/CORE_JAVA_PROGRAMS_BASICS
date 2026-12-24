package com.basics;

public class Task18 {
	String EmployeeName; 
	Double Salary;
	String  CompanyName; 
	
	//one arg constructor
	Task18(String EmployeeName){
		this.EmployeeName = EmployeeName;
	}
	
	// two arg constructor
	Task18 (String EmployeeName, Double Salary){
		this.EmployeeName= EmployeeName;
		this.Salary = Salary ;
	}
	
	// three arg constructor
	Task18(String EmployeeName , Double Salary , String  CompanyName){
		this.EmployeeName = EmployeeName;
		this.Salary = Salary;
		this.CompanyName = CompanyName;
	}
	
	//no-arg constructor 
	Task18(){
		System.out.println("No arg Constructor");
		EmployeeName = "unknown";
		Salary = 100.0;
		CompanyName = "unknown";
		
	}
	
	
	public static void main(String[] args) {
		Task18 t = new Task18();
		t.display();
		
		Task18 t1 = new Task18("Ramesh");
		t1.display();
		
		Task18 t2 = new Task18("Ramesh", 60000.00);
		t2.display();
		
		Task18 t3 = new Task18("Sadhwika", 28000.00 , "infosys");
		t3.display();
		
		
		
	}
	
	void display() {
		System.out.println("Employee Name : " +EmployeeName);
		System.out.println("Salary : "+Salary);
		System.out.println("Company Name : "+CompanyName);
		System.out.println();
	}

}
