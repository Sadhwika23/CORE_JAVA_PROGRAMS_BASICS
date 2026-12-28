package looopingStatements;
import java.util.Scanner;
public class Palindrome {
	public static void main(String[] args) {
		int palindrome = 0 ;
		Scanner sc = new Scanner (System .in);
		System.out.println("Enter a Number");
		int number = sc.nextInt();
		
		for( int i = number ; i >0 ; i= i/10) {
			 palindrome = palindrome * 10 + i%10;
		}
		if (number == palindrome) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not a Palindrome");
		}
		sc.close();

	}

}
