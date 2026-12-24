package javaBasicsProgramsPractice;

import java.util.Scanner;

public class RestaurantBillingSystem_SwitchCase6 {
	public static void main(String[] args) {
		int price;
		double totalBill = 0;
		String yn = "";
		double StartersTotalBill = 0;
		double MainCourseBill = 0;
		double dessertsTotalBill = 0;
		double membershipDiscount = 0;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name:");
		String name = sc.next();

		do {
			System.out.println("Enter Choice:" + "1. Starters\r\n" + "2. Main Course\r\n" + "3. Desserts\r\n"
					+ "4. MemberShip Access\r\n" + "5. Exit\n");
			int choice = sc.nextInt();

			switch (choice) {

			case 1 -> {
				String vyn = "";

				do {
					System.out.println("enter Itemchoice:" + "1. Veg Manchuria  - ₹120\r\n"
							+ "2. Paneer Tikka   - ₹180\r\n" + "3. French Fries   - ₹100\n");
					int itemChoice = sc.nextInt();

					switch (itemChoice) {
					case 1 -> {
						price = 120;
						System.out.println("Veg Manchuria: " + price);
						System.out.println("Enter quantity");
						int quantity = sc.nextInt();

						if (quantity <= 0) {
							System.out.println("invalid");
						} else {
							double itemTotal = price * quantity;
							StartersTotalBill = StartersTotalBill + itemTotal;
							totalBill = totalBill + itemTotal;
							System.out.println("Total starters Cost:" + StartersTotalBill);
						}
					}

					case 2 -> {
						price = 180;
						System.out.println("Paneer Tikka: " + price);
						System.out.println("Enter quantity");
						int quantity = sc.nextInt();

						if (quantity <= 0) {
							System.out.println("invalid");
						} else {
							double itemTotal = price * quantity;
							StartersTotalBill = StartersTotalBill + itemTotal;
							totalBill = totalBill + itemTotal;
							System.out.println("Total starters Cost:" + StartersTotalBill);
						}
					}

					case 3 -> {
						price = 100;
						System.out.println("French Fries: " + price);
						System.out.println("Enter quantity");
						int quantity = sc.nextInt();

						if (quantity <= 0) {
							System.out.println("invalid");
						} else {
							double itemTotal = price * quantity;
							StartersTotalBill = StartersTotalBill + itemTotal;
							totalBill = totalBill + itemTotal;
							System.out.println("Total starters Cost:" + StartersTotalBill);
						}
					}
					default -> System.out.println("invalid choice");
					}
					System.out.println("Do You Want To Continue with Starters ? click Y - yes or N - no ");
					vyn = sc.next();

				} while (vyn.equalsIgnoreCase("Y"));
				System.out.println("Starters Bill: " + StartersTotalBill);

			}
			case 2 -> {
				String mcyn = "";

				do {
					System.out.println("Enter Choice:" + "1. Veg Biryani    - ₹200\r\n" + "2. Paneer Biryani - ₹250\r\n"
							+ "3. Meals          - ₹150\n ");
					int itemChoice = sc.nextInt();

					switch (itemChoice) {
					case 1 -> {
						price = 200;
						System.out.println(" Veg Biryani: " + price);
						System.out.println("Enter quantity");
						int quantity = sc.nextInt();

						if (quantity <= 0) {
							System.out.println("invalid");
						} else {
							double itemTotal = price * quantity;
							MainCourseBill = MainCourseBill + itemTotal;
							totalBill = totalBill + itemTotal;
							System.out.println("Total Cost:" + MainCourseBill);
						}
					}

					case 2 -> {
						price = 250;
						System.out.println("Paneer Biryani: " + price);
						System.out.println("Enter quantity");
						int quantity = sc.nextInt();

						if (quantity <= 0) {
							System.out.println("invalid");
						} else {
							double itemTotal = price * quantity;
							MainCourseBill = MainCourseBill + itemTotal;
							totalBill = totalBill + itemTotal;
							System.out.println("Total Cost:" + MainCourseBill);
						}
					}

					case 3 -> {
						price = 150;
						System.out.println("Meals: " + price);
						System.out.println("Enter quantity");
						int quantity = sc.nextInt();

						if (quantity <= 0) {
							System.out.println("invalid");
						} else {
							double itemTotal = price * quantity;
							MainCourseBill = MainCourseBill + itemTotal;
							totalBill = totalBill + itemTotal;
							System.out.println("Total Cost:" + MainCourseBill);
						}
					}
					default -> System.out.println("invalid choice");
					}
					System.out.println("Do You Want To Continue with Main Course ? click Y - yes or N - no ");
					mcyn = sc.next();

				} while (mcyn.equalsIgnoreCase("Y"));
				System.out.println("Main Course Bill: " + MainCourseBill);
			}

			case 3 -> {
				String dyn = "";
				do {
					System.out.println("Enter Your Choice :" + "1. Ice Cream      - ₹80\r\n"
							+ "2. Gulab Jamun    - ₹100\r\n" + "3. Brownie        - ₹150\n");
					int itemChoice = sc.nextInt();

					switch (itemChoice) {
					case 1 -> {
						price = 80;
						System.out.println("Ice Cream " + price);
						System.out.println("Enter quantity");
						int quantity = sc.nextInt();

						if (quantity <= 0) {
							System.out.println("invalid");
						} else {
							double itemTotal = price * quantity;
							dessertsTotalBill = dessertsTotalBill + itemTotal;
							totalBill = totalBill + itemTotal;
							System.out.println("Total Cost:" + dessertsTotalBill);
						}
					}

					case 2 -> {
						price = 100;
						System.out.println("Gulab Jamun " + price);
						System.out.println("Enter quantity");
						int quantity = sc.nextInt();

						if (quantity <= 0) {
							System.out.println("invalid");
						} else {
							double itemTotal = price * quantity;
							dessertsTotalBill = dessertsTotalBill + itemTotal;
							totalBill = totalBill + itemTotal;
							System.out.println("Total Cost:" + dessertsTotalBill);
						}
					}

					case 3 -> {
						price = 150;
						System.out.println("Brownie " + price);
						System.out.println("Enter quantity");
						int quantity = sc.nextInt();

						if (quantity <= 0) {
							System.out.println("invalid");
						} else {
							double itemTotal = price * quantity;
							dessertsTotalBill = dessertsTotalBill + itemTotal;
							totalBill = totalBill + itemTotal;
							System.out.println("Total Cost:" + dessertsTotalBill);
						}
					}
					default -> System.out.println("invalid choice");
					}
					System.out.println("Do You Want To Continue with Desserts ? click Y - yes or N - no ");
					dyn = sc.next();

				} while (dyn.equalsIgnoreCase("Y"));
				System.out.println("Desserts Bill: " + dessertsTotalBill);
			}

			case 4 -> {
				if (totalBill <= 0) {
					System.out.println("Please select at least one item");
				} else {
					System.out.println("Do You Have Membership ");
					boolean membership = sc.nextBoolean();

					if (membership) {
						membershipDiscount = (totalBill * 10 / 100);

					} else {
						membershipDiscount = 0;
					}
					yn = "n";
				}
			}

			case 5 -> {
				System.out.println("Thank you for visiting Vcube Restaurant!");
				yn = "n";
			}
			default -> System.out.println("invalid choice");
			}

			if (!yn.equalsIgnoreCase("n")) {
				System.out.println("Do you want to continue with Category? Click Y for yes, N for no");
				yn = sc.next();
			}

		} while (yn.equalsIgnoreCase("Y"));

		System.out.println("========== VCUBE RESTAURANT ==========");
		System.out.println("Customer Name: " + name);
		System.out.println("--------------------------------------");
		System.out.println("Starters: " + StartersTotalBill);
		System.out.println("Main Course: " + MainCourseBill);
		System.out.println("Desserts: " + dessertsTotalBill);
		System.out.println("--------------------------------------");
		System.out.println("SubTotal " + totalBill);
		System.out.println();
		System.out.println("Membership Discount (10%): " + membershipDiscount);
		double amountafterdiscount = totalBill - membershipDiscount;
		System.out.println("Amount after discount: " + amountafterdiscount);
		double gst = amountafterdiscount * 5 / 100;
		System.out.println("GST (5%): " + gst);
		System.out.println("Grand Total: " + (amountafterdiscount + gst));
		System.out.println("========== THANK YOU ==========");
		sc.close();
	}
}
