package javaBasicsProgramsPractice;

import java.util.Scanner;

public class ArithmeticOperations_SwitchCase4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number");
		double a = sc.nextDouble();

		System.out.println("Enter Second Number");
		double b = sc.nextDouble();

		System.out.println("Enter Operator : + - * / % ");
		char operator = sc.next().charAt(0);

		switch (operator) {
		case '+' -> System.out.println("Addition:" + (a + b));
		case '-' -> System.out.println("Subtraction:" + (a - b));
		case '*' -> System.out.println("Multiplication:" + (a * b));
		case '/' -> System.out.println("Division:" + (a / b));
		case '%' -> System.out.println("Modulus:" + (a % b));
		default -> System.out.println(" Invalid Operator");

		}
		sc.close();

	}

}
