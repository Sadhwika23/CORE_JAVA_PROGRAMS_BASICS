package looopingStatements;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int armstrongNumber = 0;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();

		for (int i = number; i > 0; i = i / 10) {
			int n = i % 10;
			armstrongNumber = armstrongNumber + n * n * n;
		}
		
		if(number == armstrongNumber) {
			System.out.println("Armstrong Number");
		}else {
			System.out.println("Not an Armstrong Number");
		}
		sc.close();

	}

}
