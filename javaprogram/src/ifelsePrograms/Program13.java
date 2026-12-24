package ifelsePrograms;

import java.util.Scanner;

public class Program13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter side1:");
		int a = sc.nextInt();

		System.out.println("Enter side2:");
		int b = sc.nextInt();

		System.out.println("Enter side3:");
		int c = sc.nextInt();

		if (a <= 0 || b <= 0 || c <= 0) {
			System.out.println("Invalid triangle");
		} else if (a + b <= c || a+c <=b || b+c <= a) {
			System.out.println("Invalid triangle");
		} else if (a == b && a == c && b == c) {
			System.out.println("Equilateral triangle");
		} else if (a == b || a == c || b == c) {
			System.out.println("Isosceles triangle");
		} else {
			System.out.println("Scalene triangle");
		}
		sc.close();
	}

}
