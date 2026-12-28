package com.basics;

import java.util.Scanner;

//Take a single alphabet character and check whether
//it is a vowel (a, e, i, o, u in both cases) or a consonant.
public class Task26 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Character");
		char c = sc.next().charAt(0);

		if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U' || c == 'a' || c == 'e' || c == 'i' || c == 'o'
				|| c == 'u') {
			System.out.println("vowels");
		} else if (c > 'a' && c < 'z' || c > 'A' && c < 'Z') {
			System.out.println("consonant");
		} else {
			System.out.println("not a character");
		}

	}
}