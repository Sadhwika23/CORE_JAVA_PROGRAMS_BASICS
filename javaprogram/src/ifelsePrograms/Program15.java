package ifelsePrograms;

import java.util.Scanner;

public class Program15 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Amount:");
		int a = sc.nextInt();

		System.out.println("Enter Withdrawal amount:");
		int b = sc.nextInt();

		if (b <= 0) {
			System.out.println("Invalid withdrawal amount");
		} else if (b % 100 != 0) {
			System.out.println("Enter amount in multiples of 100");
		} else if (b > a) {
			System.out.println("Insufficient balance");
		} else if ((a - b) < 500) {
			System.out.println("Minimum balance of 500 must be maintained");
		} else {
			System.out.println("withdrawal successfull ! ");
			System.out.println("withdraw amount: " + b + "   Balanced Amount : " + (a - b));
		}
		sc.close();
	}

}
