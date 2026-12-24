package ifelsePrograms;

import java.util.Scanner;

public class Program14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter amount:");
		int a = sc.nextInt();

		if (a < 0) {
			System.out.println("Invalid");
		}

		else if (a < 1000) {
			System.out.println("No Discount");
		} else if (a <= 4999) {
			int d = a * 5 / 100;
			System.out.println("5%");
			System.out.println(d);
			System.out.println(a - d);
		}

		else if (a <= 9999) {
			int d = a * 10 / 100;
			System.out.println("10%");
			System.out.println(d);
			System.out.println(a - d);
		} else {
			int d = a * 15 / 100;
			System.out.println("15%");
			System.out.println(d);
			System.out.println(a - d);
		}
		sc.close();

	}

}
