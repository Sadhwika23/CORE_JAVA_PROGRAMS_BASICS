package ifelsePrograms;

import java.util.Scanner;

public class HRInterviewSelection {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your Name:");
		String s = sc.next();

		System.out.println("Has Completed Graduation: ");
		boolean HasCompletedGraduation = sc.nextBoolean();

		if (HasCompletedGraduation) {

			System.out.println("Enter Your Percentage: ");
			double Percentage = sc.nextDouble();

			if (Percentage >= 60) {

				System.out.println("Do You Have Any Backlogs:");
				boolean havaAnyBacklogs = sc.nextBoolean();

				if (!havaAnyBacklogs) {

					System.out.println("Do You Have Communication Skills:");
					boolean CommunicationSkills = sc.nextBoolean();

					if (CommunicationSkills) {
						System.out.println("Eligible for Technical Interview");

						System.out.println("How much You scored in Technical Interview:");
						double Score = sc.nextDouble();

						if (Score >= 60) {

							System.out.println("Hom much You Scored in logical reasoning round:");
							double logicalreasoninground = sc.nextDouble();

							if (logicalreasoninground >= 50) {
								System.out.println("Are You willing to relocate");
								boolean willingtorelocate = sc.nextBoolean();

								if (willingtorelocate) {
									System.out.println("congratualations!" + s + " You are selected");
								} else {
									System.out.println("Sorry!");
								}
							} else {
								System.out.println("Rejected");
							}

						} else {
							System.out.println("Sorry Better Luck NextTime");
						}

					} else {
						System.out.println("Rejected due to Communication Skills");
					}
				} else {
					System.out.println("Sorry Better Luck Next Time");
				}

			} else {
				System.out.println("Rejected due to Percentage");
			}
		} else {
			System.out.println("Not Eligible");
		}
		sc.close();
	}
}
