package com.basics;
//1. Create an "Employee" class with "employeeId", "employeeName", and "salary".
//Create a parameterized constructor and a copy constructor to copy the details of an existing employee 
//into a new object. Generate a unique employee ID for every new object using a static counter.
public class Task22 {
	static int countEmployee_id=100 ;
	
	int employee_id ;
	String employeeName;
	double salary;
	
	Task22(String employeeName ,double salary){
		countEmployee_id++;
		this.employee_id = countEmployee_id;
		this.employeeName = employeeName;
		this.salary = salary;
	}
	
	Task22(Task22 t1){
		this.employee_id = t1.employee_id ;
		this.employeeName = t1.employeeName;
		this.salary = t1.salary;
	}

	public static void main(String[] args) {
		Task22 t = new Task22("priya" , 20000.00);
		t.details();
		
		Task22 t1 = new Task22(t);
		t1.details();
		
		Task22 t2 = new Task22( "sadhwika" , 20000.00);
		t2.details();
		
		
		
		
	}
	
	void details() {
		System.out.println(employee_id);
		System.out.println(employeeName);
		System.out.println(salary);
		System.out.println();
	}

}
