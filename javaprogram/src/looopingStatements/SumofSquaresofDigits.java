package looopingStatements;

import java.util.Scanner;

public class SumofSquaresofDigits {

	public static void main(String[] args) {
		int sum = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();

		for (int i = number; i > 0; i = i / 10) {
			int n = i % 10;
			sum = sum + n * n;
		}
		System.out.println("Sum of squares of digits = " + sum);

		sc.close();
	}

}
