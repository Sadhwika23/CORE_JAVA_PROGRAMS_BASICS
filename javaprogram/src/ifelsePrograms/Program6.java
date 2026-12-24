package ifelsePrograms;

import java.util.Scanner;

public class Program6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Value1:");
		int a = sc.nextInt();
		
		System.out.println("Enter Value2:");
		int b = sc.nextInt();
		
		System.out.println("Enter Value3:");
		int c = sc.nextInt();
		
		if(a>=b && a>=c) {
			System.out.println(a+ " is greater");
		}
		else if (b>=a && b>=c) {
			System.out.println(b+ " is greater");
		}
		else if (c >=a && c>=b) {
			System.out.println(c+ " is greater");
		}
		else {
			System.out.println("equal");
		}
		
		sc.close();

	}

}
