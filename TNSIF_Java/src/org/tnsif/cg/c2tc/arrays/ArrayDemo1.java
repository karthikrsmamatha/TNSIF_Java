package org.tnsif.cg.c2tc.arrays;

public class ArrayDemo1 {

	public static void main(String[] args) {
		//Static array
		int nums[]= {5,6,7,8}; 
		System.out.println(nums[2]);
		nums[2]=9;
		System.out.println(nums[2]);
		
		//Dynamic array
		int num1[]=new int[4];
		num1[0]=2;
		num1[1]=4;
		num1[2]=3;
		num1[3]=6;
		
		System.out.println("Dynamic Array");
		for(int i=0;i<=3;i++)
			System.out.println(num1[i]);

	}

}
