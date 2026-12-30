package looopingStatements;

import java.util.Scanner;

public class FibonacciSeriesUsingRange {

	public static void main(String[] args) {
		int firstNumber = 0;
		int secondNumber = 1 ;
		int thirdNumber = 0 ;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Starting Range");
		int start = sc.nextInt();
		
		System.out.println("Enter Ending Range");
		int end = sc.nextInt();
		
		for( int i = 0 ; i <=end ; i++ ) {
			if(firstNumber >= start && firstNumber <= end) {
				System.out.println(firstNumber);
			}
				thirdNumber = firstNumber + secondNumber;
				firstNumber = secondNumber;
				secondNumber = thirdNumber;
			}
		sc.close();
			
			
		}

	}


