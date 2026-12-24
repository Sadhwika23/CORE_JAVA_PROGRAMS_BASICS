package com.basics;

public class Test1 {
	static int count;

	{
		count++;
	}

	public static void main(String[] args) {
		Test1 a = new Test1();
		Test1 b = new Test1();
		Test1 c = new Test1();
		System.out.println(count);
	}

}
