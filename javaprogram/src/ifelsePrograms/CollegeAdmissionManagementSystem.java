package ifelsePrograms;

import java.util.Scanner;

public class CollegeAdmissionManagementSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Name:");
		String name = sc.next();

		System.out.println("Enter Age:");
		int age = sc.nextInt();

		if (age >= 17) {

			System.out.println("Enter Your 12th Grade Percentage:");
			double percentage = sc.nextDouble();

			if (percentage >= 50) {
				System.out.println("Enter Entrance Exam Score:");
				int entranceExamScore = sc.nextInt();

				if (entranceExamScore < 0 || entranceExamScore > 100) {
					System.out.println("invalid marks");
				} else {
					if (entranceExamScore >= 90 && entranceExamScore <= 100) {
						System.out.println("Excellent performance");
					} else if (entranceExamScore >= 75) {
						System.out.println("Very good performance");
					} else if (entranceExamScore >= 60) {
						System.out.println("Good performance");
					} else if (entranceExamScore >= 50) {
						System.out.println("Average performance");
					} else {
						System.out.println("Not Qualified");
					}
					
					if(entranceExamScore>=50) {
					System.out.println("Select Preferred Course" + "- 1 → Computer Science\r\n"
							+ "- 2 → Electronics\r\n" + "- 3 → Mechanical\r\n" + "- 4 → Civil");
					int preferredCourse = sc.nextInt();

					if (preferredCourse > 0 && preferredCourse < 5) {
						if(preferredCourse == 1) {
							System.out.println("selected Course - computer Science");
						}else if (preferredCourse == 2) {
							System.out.println("selected Course - Electonics");
						}else if (preferredCourse == 3) {
							System.out.println("selected Course - Mechanical");
						}else if(preferredCourse == 4) {
							System.out.println("selected Course - Civil");
						}

						System.out.println("Enter Family Annual Income");
						double familyAnnualIncome = sc.nextDouble();

						if (familyAnnualIncome >0 && familyAnnualIncome <= 250000) {
							System.out.println("Eligible for scholarship");
						} else {
							System.out.println("Not eligible for scholarship");
						}

						System.out.println("is Hostel Required :");
						boolean hostelRequired = sc.nextBoolean();

						if (hostelRequired) {
							System.out.println("Need To Pay 100000");
						} else {
							System.out.println("okay! no need to pay hostel Fee");
						}

						System.out.println(name+ " Admission Confirmed");
					} else {
						System.out.println("Invalid preferred Course");
					}
				}
				}

			} else {
				System.out.println("Rejected due to academic eligibility");
			}
		} else {
			System.out.println(name+ " Not eligible for admission");
		}
		sc.close();

	}

}
