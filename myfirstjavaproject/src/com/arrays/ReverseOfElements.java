package com.arrays;

import java.util.Arrays;

//Write a Java program to print Reverse of Element in the Given Array?
//i/p: int arr[]={11,12,13,14,15,67,986}; 
//o/p:	{11,21,31,41,51,76};
public class ReverseOfElements {

	public static void main(String[] args) {
		int[] a = { 11, 12, 13, 14, 15, 67};
		for (int i = 0; i < a.length; i++) {

			int rem = a[i] % 10;// 1,2,3,4,5,6
			int lastDigit = a[i] / 10;// 1,1,1,1,1,7
			int revNum=rem * 10 + lastDigit;
			a[i]=revNum;

		}
		System.out.println(Arrays.toString(a));
	}
}
