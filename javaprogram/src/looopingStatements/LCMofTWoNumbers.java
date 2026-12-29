package looopingStatements;

public class LCMofTWoNumbers {

	public static void main(String[] args) {
		int max = 0;
		int lcm = 0 ;
		int num1 = 12;
		int num2 = 18;

		if (num1 > num2) {
			max = num1;
		} else {
			max = num2;
		}

		for (int i = 1; i <= max; i++) {
			int fm = num1 * i;
			int sm = num2 * i;
			if (fm == sm) {
				 lcm = fm;
			}
		}
		System.out.println(lcm);
	}

}