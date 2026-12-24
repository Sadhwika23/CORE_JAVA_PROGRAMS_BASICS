package com.basics;
//Write a Java program to calculate the total and average marks of a 
//student in three subjects using arithmetic operators.

public class Task24 {
	public static void main(String[] args) {
		int maths = 90;
		int science = 90;
		int social = 98;
		
		int totalMarks = maths+science+social;
		double avg = totalMarks/3;
		System.out.println("TotalMarks:" + totalMarks);
		System.out.println(avg);

	}

}
