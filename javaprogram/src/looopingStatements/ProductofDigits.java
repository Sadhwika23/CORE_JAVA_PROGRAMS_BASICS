package looopingStatements;

import java.util.Scanner;

public class ProductofDigits {

	public static void main(String[] args) {
		int product = 1;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();

		for (int i = number; i > 0; i = i / 10) {
			int n = i % 10;
			product = product * n;
		}
		System.out.println(product);

	}
}
