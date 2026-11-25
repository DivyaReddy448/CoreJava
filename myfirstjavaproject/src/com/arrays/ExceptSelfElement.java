package com.arrays;
//Write java program for product of array except self element of array 
//Eg: arr={1,2,3,4,5}
//Output : {120,60,40,30,24}

import java.util.Arrays;

public class ExceptSelfElement {

	public static void main(String[] args) {
		int[] a = {1,2,3,4,5};
		int[] b = new int[a.length];
		for(int i=0;i<a.length;i++) {
			int product=1;
			for(int j=0;j<a.length;j++) {
				if(i==j) {
					continue;
				}
				
				product=product * a[j];
				
				
				
				
				
			}
			b[i]=product;
		}
		System.out.println(Arrays.toString(b));

	}

}
