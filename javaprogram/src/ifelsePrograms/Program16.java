package ifelsePrograms;

import java.util.Scanner;

public class Program16 {

	public static void main(String[] args) {
		int reverse = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number:");
		int a = sc.nextInt();
		int original = a;

		while (a != 0) {
			reverse = reverse * 10 + (a % 10);
			a = a / 10;

		}

		if (original == reverse) {
			System.out.println("yes");
		}
		sc.close();

	}
}
