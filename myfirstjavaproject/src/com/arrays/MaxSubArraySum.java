package com.arrays;
//Write java program for Finding maxsubArray sum 
//Eg:int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
//Output : 6

public class MaxSubArraySum {

	public static void main(String[] args) {
		int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		int s=0;
		int e=0;
		int maxsum=Integer.MIN_VALUE;
		for(int i=0;i<nums.length;i++) {
			int sum=0;
			for(int j=i;j<nums.length;j++) {
				sum=sum+nums[j];
			
			if(maxsum<sum) {
				maxsum=sum;
				s=nums[i];
				e=nums[j];
			}}
		}
		System.out.println(maxsum);
		System.out.println("[" + s +" "+ e + "]");
		
}

}
