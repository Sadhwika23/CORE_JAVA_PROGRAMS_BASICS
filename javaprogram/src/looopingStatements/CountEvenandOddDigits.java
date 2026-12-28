package looopingStatements;

public class CountEvenandOddDigits {

	public static void main(String[] args) {
		int evenCount = 0;
		int oddCount = 0;
		for (int i = 583921; i > 0; i = i / 10) {
			int r = i % 10;
			if (r % 2 == 0) {
				evenCount++;
			} else {
				oddCount++;
			}
		}
		System.out.println("EvenCount: " + evenCount);
		System.out.println("OddCount: " + oddCount);

	}

}
