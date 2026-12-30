package looopingStatements;

public class CountPrimeDigits {

	public static void main(String[] args) {
		int number = 235781;
		int count = 0;

		for (int i = number; i > 0; i = i / 10) {
			int digit = i % 10;
			
			boolean isPrime = true ;
			
			if(digit<=1) {
				isPrime=false;
			}
			
			for(int j = 2 ; j<digit ; j++) {
				if(digit%j ==0) {
					isPrime = false;
				}	
			}
			
			
			if(isPrime) {
				count++;
			}
				
			}
		
		System.out.println("Number of prime digits:" + count);

	}

}
