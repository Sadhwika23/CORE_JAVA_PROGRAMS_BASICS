package com.basics;

import java.util.Scanner;

public class Task23 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("first value: ");
		int a = sc.nextInt();

		System.out.println("second value: ");
		int b = sc.nextInt();
		
		a = a^b;
		b = a^b;
		a = a^b;
		
		System.out.println(a);
		System.out.println(b);
		
		if((a&1) == 1) {
			System.out.println("odd");
		}
		else {
			System.out.println("even");
		}

	}

}
