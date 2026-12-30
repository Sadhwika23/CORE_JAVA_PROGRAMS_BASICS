package looopingStatements;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		int sum = 0 ;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();
		
		for( int i = 1 ; i < number ; i++) {
			if(number % i == 0) {
				sum = sum + i;
			}
		}
		
		
		if( number == sum) {
			System.out.println("PrefectNumber");
		}else if(number > sum){
			System.out.println("AbondentNumber");
		}else {
			System.out.println("deficient");
		}

	}

}
