package looopingStatements;

import java.util.Scanner;

public class FactorialSum {

	public static void main(String[] args) {
		
		int sum = 0 ;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int n = sc.nextInt();

		for (int i = n; i > 0; i--) {
			int f = 1;
			for(int j = i ; j>0 ; j--) {
				f = f* j;
			}
			sum = sum +f;
		}
		System.out.println(sum);
	}

}
