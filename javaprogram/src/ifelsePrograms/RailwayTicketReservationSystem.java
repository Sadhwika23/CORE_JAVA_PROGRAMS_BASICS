package ifelsePrograms;

import java.util.Scanner;

public class RailwayTicketReservationSystem {
	static double ticketCost;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Name:");
		String name = sc.next();

		System.out.println("Enter Age:");
		int age = sc.nextInt();

		if (age <= 0) {
			System.out.println("Invalid Age");
		} else {
			if (age < 5) {
				System.out.println("Ticket Free");
			} else {
				System.out.println("Enter availableTickets");
				int availableTickets = sc.nextInt();

				if (availableTickets <= 0) {
					System.out.println("Train is fully booked");
				}

				else {
					System.out.println("Enter number Of Passengers");
					int numberOfPassengers = sc.nextInt();
					if (numberOfPassengers <= 0) {
						System.out.println("invalid");
					} else {
						if (numberOfPassengers > availableTickets) {
							System.out.println("Not enough tickets available");
						} else {
							System.out.println("Enter travelClass" + "- 1 → Sleeper\r\n" + "- 2 → AC 3 Tier\r\n"
									+ "- 3 → AC 2 Tier\r\n" + "- 4 → AC First Class ");
							int travelClass = sc.nextInt();
							if (travelClass < 1 || travelClass > 4) {
								System.out.println("invalid travelClass");
							} else {
								if (travelClass == 1) {
									System.out.println("selected travelClass - Sleeper");
									ticketCost = numberOfPassengers * 350;
								} else if (travelClass == 2) {
									System.out.println("selected travelClass - Ac 3 Tier");
									ticketCost = numberOfPassengers * 650;
								} else if (travelClass == 3) {
									System.out.println("selected travelClass - AC 2 Tier");
									ticketCost = numberOfPassengers * 1000;
								} else if (travelClass == 4) {
									System.out.println("selected travelClass - AC First Class");
									ticketCost = numberOfPassengers * 1500;
								}

								System.out.println("Do You hasSeniorCitizenID");
								boolean hasSeniorCitizenID = sc.nextBoolean();

								if (hasSeniorCitizenID && age >= 60) {
									System.out.println("You Have concession");
									double concession = (ticketCost * 20 / 100);
									double finalTicketCost = ticketCost - concession;
									System.out.println(name+" Final Ticket Cost " + finalTicketCost);
								} else {
									System.out.println(" no Concession");
									System.out.println(name+ " Final Ticket Cost : " + ticketCost);
								}
								sc.close();

							}

						}
					}
				}
			}
		}

	}

}
