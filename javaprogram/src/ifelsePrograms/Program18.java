package ifelsePrograms;

import java.util.Scanner;

public class Program18 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter purchaseAmount: ");
		int a = sc.nextInt();
		int d = 0;

		if (a >= 5000) {
			d = a * 10 / 100;
			System.out.println("purchase Amount: " + a);
			System.out.println("Discount: " + d);
			System.out.println("Final Price: " + (a - d));
		} else {
			d = a * 0 / 100;
			System.out.println("purchase Amount: " + a);
			System.out.println("Discount: " + d);
			System.out.println("Final Price: " + (a - d));

		}
	}

}
