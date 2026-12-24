package ifelsePrograms;

import java.util.Scanner;

public class Program5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Value1:");
		int value1 = sc.nextInt();
		
		System.out.println("Enter Value2:");
		int value2 = sc.nextInt();
		
		if(value1 > value2) {
			System.out.println("value1");
		}
		
		else if (value1 < value2){
			System.out.println("value2");
		}
		else {
			System.out.println("equal");
		}
		
		sc.close();
		

	}

}
