package looopingStatements;

public class CountPositiveNumbers {

	public static void main(String[] args) {
		int count = 0;
		for (int i = -10; i <= 20; i++) {
			if (i > 0) {
				count++;
			}
		}
		System.out.println("Total positive numbers : "+count);
	}

}
