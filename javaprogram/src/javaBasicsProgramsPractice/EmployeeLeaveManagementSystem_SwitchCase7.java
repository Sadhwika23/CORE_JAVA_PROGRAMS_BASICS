package javaBasicsProgramsPractice;

import java.util.Scanner;

public class EmployeeLeaveManagementSystem_SwitchCase7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name:");
		String name = sc.next();

		System.out.println(
				"Enter Leave Type:" + "1	Casual Leave	\r\n" + "2	Sick Leave\r\n" + "3	Earned Leave\n");
		int leaveType = sc.nextInt();

		switch (leaveType) {
		case 1 -> {
			System.out.println("Enter Availabe Leaves");
			int availableLeaves = sc.nextInt();
			System.out.println("How Many days You Want Leave:");
			int daysCount = sc.nextInt();
			if (daysCount <= 0 || availableLeaves <= 0 || daysCount > 5) {
				System.out.println("invalid");
			} else if (daysCount > availableLeaves) {
				System.out.println("You Dont have that many Hoildays");
			} else {
				System.out.println("Leave Approved");
			}
		}

		case 2 -> {
			System.out.println("Enter Availabe Leaves");
			int availableLeaves = sc.nextInt();
			System.out.println("How Many days You Want Leave:");
			int daysCount = sc.nextInt();
			if (daysCount <= 0 || availableLeaves <= 0 || daysCount > 10) {
				System.out.println("invalid");
			} else if (daysCount > availableLeaves) {
				System.out.println("You Dont have that many Hoildays");
			} else {
				System.out.println("Leave Approved");
			}
		}

		case 3 -> {
			System.out.println("Enter Availabe Leaves");
			int availableLeaves = sc.nextInt();
			System.out.println("How Many days You Want Leave:");
			int daysCount = sc.nextInt();
			if (daysCount <= 0 || availableLeaves <= 0 || daysCount > 15) {
				System.out.println("invalid");
			} else if (daysCount > availableLeaves) {
				System.out.println("You Dont have that many Hoildays");
			} else {
				System.out.println("Leave Approved");
			}
		}
		default -> System.out.println("invalid choice");
		}
		sc.close();

	}
}
