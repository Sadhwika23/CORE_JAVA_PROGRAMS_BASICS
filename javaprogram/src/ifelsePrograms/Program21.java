package ifelsePrograms;

import java.util.Scanner;

public class Program21 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Four Digit:");
		int a = sc.nextInt();

		int firstDigit = 0;
		int SecondDigit = 0;
		int thirdDigit = 0;
		int lastDigit = 0;
		int reverse = 0;
		int largest = 0;
		int smallest = 9;

		if (a != 0) {

			lastDigit = a % 10;
			reverse = reverse * 10 + (a % 10);
			a = a / 10;
			if (lastDigit > largest) {
				largest = lastDigit;
			}
			if (lastDigit < smallest) {
				smallest = lastDigit;
			}
			

			thirdDigit = a % 10;
			reverse = reverse * 10 + (a % 10);
			a = a / 10;
			if (thirdDigit > largest) {
				largest = thirdDigit;
			}
			if (thirdDigit < smallest) {
				smallest = thirdDigit;
			}

			
			SecondDigit = a % 10;
			reverse = reverse * 10 + (a % 10);
			a = a / 10;
			if (SecondDigit > largest) {
				largest = SecondDigit;
			}
			if (SecondDigit < smallest) {
				smallest = SecondDigit;
			}

			
			firstDigit = a % 10;
			reverse = reverse * 10 + (a % 10);
			a = a / 10;
			if (firstDigit > largest) {
				largest = firstDigit;
			}
			if (firstDigit < smallest) {
				smallest = firstDigit;
			}

		}

		System.out.println("FirstDigit:" + firstDigit);
		System.out.println("SecondDigit: " + SecondDigit);
		System.out.println("Third digit: " + thirdDigit);
		System.out.println("Fourth digit: " + lastDigit);
		System.out.println();

		System.out.println("First and last digit sum: " + (firstDigit + lastDigit));
		System.out.println("Middle digits sum: " + (SecondDigit + thirdDigit));
		System.out.println("Difference between largest and smallest digit: " + (largest - smallest));
		System.out.println("Reverse number: " + reverse);

		if ((firstDigit + lastDigit) == (SecondDigit + thirdDigit)) {
			System.out.println("two sums are equal");
		} else {
			System.out.println("two sums are not equal");
		}
		
		sc.close();
	}

}
