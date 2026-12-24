package ifelsePrograms;

import java.util.Scanner;

//Store a hardcoded string "Java123". 
//Take a string input and print "Access Granted" if both strings match.
public class Program2 {

	public static void main(String[] args) {
		String s1 = "java123";
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		String string = sc.next();
		
		if(s1.equals(string)) {
			System.out.println("Access Granted");
		}
		else {
			System.out.println("Not Granted");
		}
		
		sc.close();
	}

}
