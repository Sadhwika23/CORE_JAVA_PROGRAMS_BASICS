package looopingStatements;

public class SecondLargestDigit {

	public static void main(String[] args) {
		int number = 583921;
		int largest = 0;
		int secondLargest = 0;
		
		for(int i = number ; i >0 ; i= i/10) {
			int digit = i%10;
			
			if(digit >= largest) {
				secondLargest = largest;
				largest = digit;
				
			}
			
			else if(digit <=largest && digit >= secondLargest ) {
				secondLargest = digit;
			}
		}
		System.out.println(largest);
		System.out.println(secondLargest);

	}

}
