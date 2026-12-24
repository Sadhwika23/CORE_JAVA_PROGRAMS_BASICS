package ifelsePrograms;

import java.util.Scanner;

public class Program11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Marks:");
		int a = sc.nextInt();
		
		if(a< 0 || a> 100) {
			System.out.println("Invalid marks");
		}
		else if( a>= 35) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		
		sc.close();

	}

}
