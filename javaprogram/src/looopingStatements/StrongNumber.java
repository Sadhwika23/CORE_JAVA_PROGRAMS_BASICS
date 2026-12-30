package looopingStatements;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		int sum = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();

		for (int i = n; i > 0; i = i / 10) {
			int number = i % 10;
			int factorial = 1;
			for (int j = number; j > 0; j--) {
				factorial = factorial * j;
			}
			sum = sum + factorial;
		}
		if (n == sum) {
			System.out.println("Strong Number");
		} else {
			System.out.println("Not a Strong Number");
		}
		sc.close();
	}

}
