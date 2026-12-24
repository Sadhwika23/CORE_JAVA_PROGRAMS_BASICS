package ifelsePrograms;

import java.util.Scanner;

public class MovieTicketBookingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		String name = sc.next();

		System.out.println("Enter age:");
		int age = sc.nextInt();
		if (age >= 18) {
			System.out.println("movie Rating");
			int MovieRating = sc.nextInt();

			if (MovieRating == 1 || MovieRating == 2) {
				System.out.println("Movie not recommended.");
			} else if (MovieRating == 3) {
				System.out.println("Average movie.");
			} else if (MovieRating == 4) {
				System.out.println("Good movie.");
			} else if (MovieRating == 5) {
				System.out.println("Excellent movie");
			} else {
				System.out.println("Invalid Rating");
			}

			if (MovieRating >= 3 && MovieRating <= 5) {
				System.out.println("Number Of Tickets:");
				int numberOfTickets = sc.nextInt();

				System.out.println("Available Seats:");
				int avalibileSeats = sc.nextInt();
				if (numberOfTickets > 0) {
					if (numberOfTickets <= avalibileSeats) {
						System.out.println("Tickets Available");

						System.out.println("Do You have Premium Membership:");
						boolean premiumMembership = sc.nextBoolean();

						if (premiumMembership) {
							System.out.println("You have Premium booking benefits.");
						} else {
							System.out.println("Go for Regular Booking");
						}

						System.out.println("Do You Need any Snacks");
						boolean snacks = sc.nextBoolean();

						if (snacks) {
							System.out.println("Snacks added to booking.");
							System.out.println(name + " Your ticket Booking & snaks are confirmed.");
						} else {
							System.out.println("No snacks selected");
							System.out.println(name + " Your ticket Booking is confirmed.");
						}
					} else {
						System.out.println("Not enough seats");
					}
				} else {
					System.out.println("Invalid ticket count");
				}
			}
		} else {
			System.out.println("Not eligible for this movie.");
		}
		sc.close();
	}

}
