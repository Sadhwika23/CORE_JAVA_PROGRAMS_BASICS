package ifelsePrograms;

import java.util.Scanner;

//Given an integer, print "Even" if it is divisible by 2 else print "odd"
public class Program3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int Number = sc.nextInt();

		if (Number % 2 == 0) {
			System.out.println("Even");
		} else {
			System.out.println("Odd");
		}
		sc.close();
	}

}
