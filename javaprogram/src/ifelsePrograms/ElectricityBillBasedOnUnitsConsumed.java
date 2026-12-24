package ifelsePrograms;

import java.util.Scanner;

/* 
1. Calculate the total electricity bill based on units consumed:
      • First 50 units: ₹0.50/unit
      • Next 100 units (51–150): ₹0.75/unit
      • Next 100 units (151–250): ₹1.20/unit
      • Above 250 units: ₹1.50/unit
*/
public class ElectricityBillBasedOnUnitsConsumed {

	public static void main(String[] args) {
		double totalElectrictyBill = 0;
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter consumed units:");
		double consumedUnits = sc.nextDouble();
		if (consumedUnits < 0) {
			System.out.println("invalid consumedunits");
		}else {
		if (consumedUnits <= 50) {
			totalElectrictyBill = consumedUnits * 0.50;
		} else if (consumedUnits <= 150) {
			totalElectrictyBill = (50 * 0.50) + ((consumedUnits - 50) * 0.75);
		} else if (consumedUnits <= 250) {
			totalElectrictyBill = (50 * 0.50) + (100 * 0.75) + ((consumedUnits - 150) * 1.20);
		} else {
			totalElectrictyBill = (50 * 0.50) + (100 * 0.75) + (150 * 1.20) + ((consumedUnits - 250) * 1.50);
		}
		}

		System.out.println(totalElectrictyBill);

		sc.close();

	}

}
