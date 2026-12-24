package ifelsePrograms;

import java.util.Scanner;

public class Program19 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter three Digit:");
		int a = sc.nextInt();

		int firstDigit = 0;
		int middleDigit = 0;
		int lastDigit = 0;
		int sum = 0;
		int product = 1;
		int reverse = 0;

		if (a != 0) {
			System.out.println("lastDigit: " + (a % 10));
			lastDigit = a % 10;
			reverse = reverse * 10 + (a % 10);
			sum = sum + (a % 10);
			product = product * (a % 10);
			a = a / 10;

			System.out.println("middleDigit: " + (a % 10));
			middleDigit = a % 10;
			reverse = reverse * 10 + (a % 10);
			sum = sum + (a % 10);
			product = product * (a % 10);
			a = a / 10;

			System.out.println("firstDigit: " + (a % 10));
			firstDigit = a % 10;
			reverse = reverse * 10 + (a % 10);
			sum = sum + (a % 10);
			product = product * (a % 10);
			a = a / 10;
		}

		System.out.println("Sum of digits:" + sum);
		System.out.println("Product of digits:" + (product));
		System.out.println("Reverse of number: " + reverse);
		if (firstDigit + lastDigit == middleDigit) {
			System.out.println("Condition satisfied");
		} else {
			System.out.println("not satisfied");
		}
		sc.close();
	}
}
