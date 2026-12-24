package ifelsePrograms;

import java.util.Scanner;

public class Program12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter units:");
		int a = sc.nextInt();

		if (a < 0) {
			System.out.println("Invalid Units");
		}

		else if (a >= 0 && a <= 100) {
			System.out.println("Low consumption");
		}

		else if (a >= 101 && a <= 200) {
			System.out.println("Medium consumption");
		}

		else {
			System.out.println("High consumption");
		}

		sc.close();

	}

}
