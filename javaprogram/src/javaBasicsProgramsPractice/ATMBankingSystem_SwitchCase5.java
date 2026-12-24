package javaBasicsProgramsPractice;

import java.util.Scanner;

public class ATMBankingSystem_SwitchCase5 {

	public static void main(String[] args) {
		double initialaccountbalance = 10000.00;
		int pin = 1234;

		Scanner sc = new Scanner(System.in);
		System.out.println("Account holder name:");
		String name = sc.next();

		System.out.print("Enter Your Choice:" + "1. Check Balance\r\n" + "2. Withdraw Money\r\n"
				+ "3. Deposit Money\r\n" + "4. Change PIN\r\n" + "5. Exit\n");
		int choice = sc.nextInt();

		switch (choice) {
		case 1 -> System.out.println("Balance:" + initialaccountbalance);
		case 2 -> {
			System.out.println("Enter Your Withdrawal Amount:");
			double withdrawAmount = sc.nextDouble();
			if (withdrawAmount <= 0) {
				System.out.println("invalid");
			} else if (withdrawAmount > initialaccountbalance) {
				System.out.println("Insufficient Balance");
			} else {
				System.out.println("Amount Successfully Withdraw");
				initialaccountbalance = initialaccountbalance - withdrawAmount;
				System.out.println(name + " After Withdrawal Your Account Balance: " + initialaccountbalance);
			}
		}
		case 3 -> {
			System.out.println("Enter Deposit Amount:");
			double depositAmount = sc.nextDouble();
			if (depositAmount <= 0) {
				System.out.println("Invalid ");
			} else {

				System.out.println("Successfully amount deposited");
				initialaccountbalance = initialaccountbalance + depositAmount;
				System.out.println(name + " After Deposit Your Account Balance: " + initialaccountbalance);
			}
		}
		case 4 -> {
			System.out.println("Enter Old Pin");
			int oldPin = sc.nextInt();
			if (oldPin == pin) {

				System.out.println("Verified");
				System.out.println("Enter New Pin - must contain 4 digits");
				int updatedpin = sc.nextInt();
				if (updatedpin > 1000 && updatedpin < 9999) {
					pin = updatedpin;
					System.out.println("Successfully PIN Updated");
				} else {
					System.out.println("must contain 4 digits");
				}

			} else {
				System.out.println("Enter correct Pin");
			}

		}
		case 5 -> System.out.println("THANK-YOU ");
		default -> System.out.println("Invalid choice");
		}
		sc.close();

	}

}
