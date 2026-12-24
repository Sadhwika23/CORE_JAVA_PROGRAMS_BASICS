package ifelsePrograms;

import java.util.Scanner;

//Take an integer input and print "Positive" if the number is greater than zero. 
//if the number is less than zero print "negative".
public class Program1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number");
		int Number = sc.nextInt();

		if (Number > 0) {
			System.out.println("Positive");
		} else {
			System.out.println("Negative");
		}
		
		sc.close();
	}

}
