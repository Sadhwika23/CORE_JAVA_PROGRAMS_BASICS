package looopingStatements;

import java.util.Scanner;

public class PrintNumbersWhoseDigitSumIsEven {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			
			if (i <= 9 && i % 2 == 0) {
				System.out.println(i);
			}

			if (i >= 10) {
				int sum = 0;
				for (int j = i; j > 0; j = j / 10) {
					int temp = j % 10;
					sum = sum + temp;
				}
				if (sum % 2 == 0) {
					System.out.println(i);
				}
			}

		}
		sc.close();

	}

}
