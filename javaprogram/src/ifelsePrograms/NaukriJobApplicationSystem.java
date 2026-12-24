package ifelsePrograms;

//A candidate applies for a Java Developer job through Naukri. 
//The company checks five details before deciding the candidate's application status.
import java.util.Scanner;

public class NaukriJobApplicationSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Name:");
		String name = sc.next();

		System.out.println("Have You Completed Your Graduation");
		boolean graduationStatus = sc.nextBoolean();

		if (graduationStatus) {

			System.out.println("Enter Your Percentage:");
			double percentage = sc.nextDouble();

			if (percentage >= 60) {
				System.out.println("Enter Your Java Skills Score:");
				int javaScore = sc.nextInt();

				if (javaScore >= 50) {
					System.out.println("Enter Your Experience:");
					int experience = sc.nextInt();

					if (experience < 0) {
						System.out.println("Invalid Experience");
					} else if (experience == 0) {
						System.out.println(name + " Eligible for Fresher Java Developer Position");
					} else if (experience <= 2) {
						System.out.println(name + " Eligible for Junior Java Developer Position");
					} else if (experience <= 5) {
						System.out.println(name + "Eligible for Java Developer Position");
					} else {
						System.out.println(name + "Eligible for Senior Java Developer Position");
					}
				} else {
					System.out.println(name + "Rejected – Insufficient Java Skills");
				}
			} else {
				System.out.println(name + "Rejected – Percentage Criteria Not Met");
			}

		} else {
			System.out.println("Not Eligible – Complete Graduation First");
		}
		sc.close();
	}

}
