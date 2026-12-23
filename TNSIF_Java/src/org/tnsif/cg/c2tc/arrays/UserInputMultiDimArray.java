package org.tnsif.cg.c2tc.arrays;
import java.util.Scanner;
public class UserInputMultiDimArray {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number of rows");
		int rows=scan.nextInt();
		System.out.println("Enter the number of columns");
		int col=scan.nextInt();
		
		int multidemensionarray[][]=new int [rows][col];
		System.out.println("Enter the array elements:");
		for (int i=0; i<rows; i++)
		{
			for (int j=0; j<col; j++)
				multidemensionarray[i][j]=scan.nextInt();
		}
		
		for (int i=0; i<rows; i++)
		{
			for (int j=0; j<col; j++) {
				System.out.print(multidemensionarray[i][j]+ " ");
			}
			System.out.println();
		}
			
		scan.close();

	}

}
