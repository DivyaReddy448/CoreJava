package com.ExceptionHandling;

import java.util.Scanner;
//Create a Java program that performs the following operations:
//Ask the user to enter two numbers as Strings.
//Convert the Strings into integers using Integer.parseInt()
//Divide the first number by the second number.
//Handle ArithmeticException if the second number is 0.
//Create an integer array containing 5 elements.
//Ask the user to enter an array index and display the element at that index.
//Handle ArrayIndexOutOfBoundsException if the index is invalid.
//if the user enters an invalid number while converting the String to an integer, handle NumberFormatException.
//Use separate catch blocks for all three exceptions.

public class UncheckedExceptions1 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		try {
			System.out.println("enter a string number:");
			String input=s.nextLine();
			int res=Integer.parseInt(input);
			System.out.println(res);
			
		}catch(NumberFormatException n) {
			System.err.println(n.toString());
		}
		try {
			System.out.println("enter a number1");
			int num1 = s.nextInt();
			System.out.println("enter a number1");
			int num2 = s.nextInt();
			int res=num1/num2;
			System.out.println("result is:" + res);
		}catch(ArithmeticException ae) {
			System.err.println(ae.toString());
			
		}try {
			int[] arr= {1,22,33,55,88};
			System.out.println("enter an index :");
			int index=s.nextInt();
			int res=arr[index];
			System.out.println("element at index " + index  + " is " + res);
		}catch(ArrayIndexOutOfBoundsException a) {
			System.err.println(a.getMessage());
			
		}finally {
			s.close();
		}

	}

}
