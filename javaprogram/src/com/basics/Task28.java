package com.basics;
//Given an integer n (e.g., n = 5), print its multiplication table up to 10 (e.g., 5 x 1 = 5).
//Given a positive integer n (e.g., n = 5), calculate its factorial (5 * 4 * 3 * 2 * 1 = 120).
import java.util.Scanner;

public class Task28 {

	public static void main(String[] args) {
		int factorial = 1 ;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		for (int i = 1; i <= 10; i++) {
 			System.out.println(n + "*" + i+ "=" +(n*i));
		}
		System.out.println();
		for(int i = n ; i> 0 ; i --) {
			factorial = factorial* i;	
		}
		System.out.println("Factorial of "+n+"="+ factorial);

	}

}
