package looopingStatements;

public class CheckNumberisprime {
	public static void main(String[] args) {
		int number = 24;
		int count = 0;
		for (int i = 1; i <= number; i++) {
			if (number % i == 0) {
				count++;
			}
		}

		if (count == 2) {
			System.out.println(number + " is a Prime");
		} else {
			System.out.println(number + " is Not a Prime");
		}
	}
}
