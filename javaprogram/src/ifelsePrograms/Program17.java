package ifelsePrograms;

import java.util.Scanner;

public class Program17 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Meter currentReading:");
		int c = sc.nextInt();

		System.out.println("Enter Meter pervoiusReading:");
		int p = sc.nextInt();

		if (c < 0 || p < 0) {
			System.out.println("Invalid Reading");
		}
		
		else if (c < p) {
			System.out.println("Invalid meter readings");
		}
		
		
		else {
			if ((c-p) == 0) {
				System.out.println("Units consumed: " +(c-p));
				System.out.println("No consumption");
			} 
			
			else if ((c - p) <= 100) {
				System.out.println("Units consumed: " +(c-p));
				System.out.println("Low consumption");
			} 
			
			else if ((c - p) <= 300) {
				System.out.println("Units consumed: " +(c-p));
				System.out.println("Medium consumption");
			} 
			
			else {
				System.out.println("Units consumed: " +(c-p));
				System.out.println("High Consumption");
			}
		}

	}

}
