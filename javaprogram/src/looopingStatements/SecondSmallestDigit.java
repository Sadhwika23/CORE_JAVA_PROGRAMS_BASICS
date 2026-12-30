package looopingStatements;

public class SecondSmallestDigit {

	public static void main(String[] args) {
		int number = 581392;
		int smallest = 9;
		int secondSmallest = 9;

		for (int i = number; i > 0; i = i / 10) {
			int digit = i % 10;

			if (digit < smallest) {
				secondSmallest = smallest;
				smallest = digit;
			}

			else if (digit > smallest && digit < secondSmallest) {
				secondSmallest = digit;
			}
		}
		System.out.println(smallest);
		System.out.println(secondSmallest);
	}

}
