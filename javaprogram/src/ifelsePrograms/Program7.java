package ifelsePrograms;

import java.util.Scanner;

public class Program7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int a = sc.nextInt();
		
		if(a %5 == 0 && a%11==0) {
			System.out.println("Divisible by both 5 and 11");
		}
		else if ( a%5 == 0) {
			System.out.println("Divisible by 5 only");
		}
		else if(a%11 == 0) {
			System.out.println("Divisible by 11 only");
		}
		else {
			System.out.println("Not divisible by 5 or 11");
		}
		
		sc.close();

	}

}
