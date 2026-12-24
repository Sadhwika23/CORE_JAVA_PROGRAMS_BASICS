package ifelsePrograms;

import java.util.Scanner;

public class Program9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int a = sc.nextInt();
		
		if(a %400 == 0 || a% 4 ==00 && a % 100 != 0){
			System.out.println("leap year");
		}
		else {
			System.out.println("not a leap year");
		}
		sc.close();

	}

}
