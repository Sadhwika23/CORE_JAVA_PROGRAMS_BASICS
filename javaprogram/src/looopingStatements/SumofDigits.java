package looopingStatements;

public class SumofDigits {

	public static void main(String[] args) {
		int sum = 0 ;
		for(int i = 58321 ; i> 0 ; i = i/10) {
			sum = sum + (i%10);
		}
		System.out.println("Sum of digits = "+sum);

	}

}
