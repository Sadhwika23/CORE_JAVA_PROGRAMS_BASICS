package javaBasicsProgramsPractice;

public class SecondLargest {
	public static void main(String[] args) {
		int a = 3;
		int b = 14;
		int c = 9;
		int largest = a;
		int secondlargest = largest;
		if (a >= b && a >= c && a >= largest) {
			secondlargest = largest;
			largest = a;
		} else if (b >= a && b >= c && b >= largest) {
			secondlargest = largest;
			largest = b;
		} else {
			secondlargest = largest;
			largest = c;
		}
		System.out.println(largest);
		System.out.println(secondlargest);
	}

}
