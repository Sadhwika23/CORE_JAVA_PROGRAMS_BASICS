package looopingStatements;

public class Reverse_Number {

	public static void main(String[] args) {
		int reverseNumber = 0;
		for (int i = 12345; i > 0; i = i / 10) {
			reverseNumber = reverseNumber * 10 + i % 10;
		}
		System.out.println("Reverse Number : " + reverseNumber);
	}
}
