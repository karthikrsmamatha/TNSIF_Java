package org.tnsif.cg.c2tc.arrays;

public class JaggedArray {

	public static void main(String[] args) {
		
		// step1 : Declare the Jagged array
		
		int [][] studentInGrade=new int[3][];
		
		// step2 : initialize sub array
		
		studentInGrade[0]=new int[2]; // Grade A has 2 students
		studentInGrade[1]=new int[3]; // Grade B has 3 students
		studentInGrade[2]=new int[1]; // Grade C has 1 student
		
		// step3 : assign values to the elements
		
		studentInGrade[0][0]=100;
		studentInGrade[0][1]=95;
		
		studentInGrade[1][0]=80;
		studentInGrade[1][1]=85;
		studentInGrade[1][2]=75;
		
		studentInGrade[2][0]=60;
		
		for(int i=0; i<studentInGrade.length; i++)
		{
			for(int j=0; j<studentInGrade[i].length; j++)
			{
				System.out.println("Grade "+ (i+1) + " student " + (j+1)+ ":" +studentInGrade[i][j]);
			}
		}
		
	}

}
