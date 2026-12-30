package looopingStatements;

public class SumOfPrimeDigits {

	public static void main(String[] args) {
		int number = 583921;
		int sum = 0 ;
		
		for(int i = number ; i>0 ; i= i/10) {
			int digit = i%10 ;
			
			boolean status = true;
			if(digit == 1) {
				status = false;
				break;
			}
			for(int j = 2 ; j<digit ; j++) {
				if(digit % j == 0) {
					status = false;
					break;
				}
			}
			if(status) {
				sum = sum+digit;
			}
		}
		System.out.println(sum);

	}

}
