package looopingStatements;

public class FindtheLargestDigit {

	public static void main(String[] args) {
		int largest = 0 ;
		for ( int i = 583921 ; i>0 ; i= i/10) {
			int l= i%10 ;
			if(l> largest ) {
				largest = l ;
			}
			
		}
		System.out.println(largest);

	}

}
