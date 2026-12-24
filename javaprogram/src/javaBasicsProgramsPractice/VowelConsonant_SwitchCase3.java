package javaBasicsProgramsPractice;

import java.util.Scanner;

public class VowelConsonant_SwitchCase3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Character");
		char character = sc.next().charAt(0);

		switch (character) {
		case 'A', 'E', 'I', 'O', 'U' -> System.out.println("vowel");
		case 'a', 'e', 'i', 'o', 'u' -> System.out.println("Vowel");
		case 'b', 'c', 'd', 'f', 'g', 'h', 'j', 'k', 'l', 'm', 'n', 'p', 'q', 'r', 's', 't', 'v', 'w', 'x', 'y', 'z' ->
			System.out.println("Consonant");
		case 'B', 'C', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'V', 'W', 'X', 'Y', 'Z' ->
			System.out.println("Consonant");

		default -> System.out.println("Invalid Character");
		}
		sc.close();
	}

}
