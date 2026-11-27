package com.arrays;
// Write java program for  missing elements in array 
//Input: arr={0,1,2,3,5}
//Output : 4
public class MissingElement {

	public static void main(String[] args) {
		int[] arr= {0,1,2,3,5,6,8};
		int n=arr[0]+1;
		for(int i=1;i < arr.length;) {
			if(n!=arr[i]) {
				System.out.println(n);
			}
			else {
				i++;
			}
			n++;
				
		}
		
		
		

	}

}
