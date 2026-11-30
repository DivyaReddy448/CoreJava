package com.sorting;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		int[] a = { 5, 8, 3, 4, 9, 2, 4,5,8,5,9 };
		int temp = 0;

		int count1 = 0;
		int count2 = 0;
		System.out.println("before sorted:" + Arrays.toString(a));
		for (int i = 0; i < a.length - 1; i++) {
			count1++;
			boolean flag=false;
			for (int j = 0; j < a.length - 1 - i; j++) {
				if (a[j] > a[j + 1]) {
					temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					flag = true;
					count2++;

				}
			}
			if(flag==false) {
				break;
			}

		}
		System.out.println("after sorted:" + Arrays.toString(a));
		System.out.println(count2);
		System.out.println(count1);

	}
}
