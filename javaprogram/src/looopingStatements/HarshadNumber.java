package looopingStatements;

import java.util.Scanner;

public class HarshadNumber {

	public static void main(String[] args) {
		int sum = 0 ;
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a number");
		int number = sc.nextInt();
		
		for(int i = number ; i>0 ; i= i/10) {
			sum = sum + (i%10);
		}
		if(number % sum == 0) {
			System.out.println("Harshad Number");
		}else {
			System.out.println("Not a HarshadNumber");
		}
		sc.close();
	}

}
