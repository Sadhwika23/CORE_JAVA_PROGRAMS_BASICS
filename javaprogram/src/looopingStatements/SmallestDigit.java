package looopingStatements;

public class SmallestDigit {

	public static void main(String[] args) {
		int smallest = 9;
		for (int i = 583921; i > 0; i = i / 10) {
			int s = i % 10;
			if (s < smallest) {
				smallest = s;
			}
		}
		System.out.println(smallest);

	}
}
