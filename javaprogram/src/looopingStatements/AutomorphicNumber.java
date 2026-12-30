package looopingStatements;

import java.util.Scanner;

public class AutomorphicNumber {

	public static void main(String[] args) {
		int Product = 1;
		int count = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = sc.nextInt();

		int square = number * number;

		for (int i = number; i > 0; i = i / 10) {
			count++;
		}

		for (int i = 1; i <= count; i++) {
			Product = Product * 10;
		}

		square = square % Product;
		if (square == number) {
			System.out.println("AutomorphicNumber");
		} else {
			System.out.println("not a AutomorphicNumber");
		}
		sc.close();
	}
}