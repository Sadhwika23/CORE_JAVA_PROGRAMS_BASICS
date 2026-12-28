package looopingStatements;

public class FactorialofaNumber {

	public static void main(String[] args) {
		int product = 1 ;
		for( int i = 1 ; i <= 5 ; i++) {
			product = product * i ;
		}
		System.out.println("Factorial of 5 ="+product);

	}

}
