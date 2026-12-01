package com.arrays;

import java.util.Scanner;

//Write a Java Program to find the K’th largest element in given integer array?
//int[] a={4,5,7,1,3} {1,3,4,5,7}
//int -> output: 1->7 2->5 3->4 4->3 5->1

public class KthSLargest {

	public static void main(String[] args) {
		int[] a = { 4, 5, 7, 1, 3 };
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Kth's Element from 1 to a.length:");
		int k = sc.nextInt();
		
		for (int i = 0; i < a.length; i++) {
			int count = 0;
			for (int j = 0; j < a.length; j++) {
				if (a[j] > a[i]) {
					count++;
				}

			}

			if (count == k - 1) {
				System.out.println(a[i]);
				break;

			}
		}

	}

}
