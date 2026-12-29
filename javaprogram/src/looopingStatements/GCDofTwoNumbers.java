package looopingStatements;

public class GCDofTwoNumbers {

	public static void main(String[] args) {
		int GCDofTwoNumbers = 0;
		int num1 = 12;
		int num1Largest = 0;
		int num2 = 18;

		for (int i = 1; i < num1; i++) {
			if (num1 % i == 0) {
				if (i > num1Largest) {
					num1Largest = i;
				}
			}
		}

		for (int i = 1; i <= num2; i++) {
			if (num2 % i == 0) {
				if (num1Largest == i) {
					GCDofTwoNumbers = num1Largest;
				}

			}
		}
		System.out.println(GCDofTwoNumbers);

	}

}
