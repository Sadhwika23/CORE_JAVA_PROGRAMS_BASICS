package looopingStatements;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		int firstNumber = 0 ;
		int SecondNumber = 1;
		int ThirdNumber = 0 ; 
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();
		
		for (int i = 1 ; i <= n ; i++) {
			System.out.println(firstNumber);
			ThirdNumber = SecondNumber+ firstNumber;
			firstNumber = SecondNumber;
			SecondNumber = ThirdNumber ;
		}
		sc.close();

	}

}
