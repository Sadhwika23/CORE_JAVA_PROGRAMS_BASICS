package looopingStatements;

public class CountTheDigits {

	public static void main(String[] args) {
		int count = 0;
		for (int i = 987654321; i > 0; i = i / 10) {
			count++;
		}
		System.out.println("Total number of digits =" + count);

	}

}
