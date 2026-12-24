package ifelsePrograms;

import java.util.Scanner;

public class Program8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Character:");
		char a = sc.next().charAt(0);
		
		if(a =='a' ||
			a=='e' ||
			a=='i'  ||
			a=='o' ||
			a=='u' ||
			a =='A' ||
			a=='E' ||
			a=='I'  ||
			a=='O' ||
			a=='U') {
			System.out.println("Vowel");
		}
		else if (a >='A' && a <='Z' || a>= 'a' && a<='z' ) {
			System.out.println("Consonant");	
		}
		else {
			System.out.println("Not an alphabet");
		}
		
		sc.close();

	}

}
