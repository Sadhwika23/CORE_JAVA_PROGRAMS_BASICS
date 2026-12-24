package ifelsePrograms;

import java.util.Scanner;

public class Program10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int a = sc.nextInt();

		if (a >= 0) {
			if (a >= 18) {
				System.out.println("Eligible to vote");
			} else {
				System.out.println("Not eligible to vote");
			}
		} else {
			System.out.println("Invalid age");
		}
		sc.close();
	}

}
