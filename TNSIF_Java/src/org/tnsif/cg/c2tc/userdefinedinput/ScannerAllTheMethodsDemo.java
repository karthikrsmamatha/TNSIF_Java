package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;
public class ScannerAllTheMethodsDemo {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter your Name: ");
		String name=scan.nextLine();
		
		System.out.println("Enter your Age: ");
		int age=scan.nextInt();
		
		System.out.println("Enter your Height: ");
		float height=scan.nextFloat();
		
		System.out.println("Are you Student: ");
		boolean isstudent=scan.nextBoolean();
		
		System.out.println("Enter your Aadhar Number: ");
		long aadhar=scan.nextLong();
		scan.nextLine();
		
		System.out.println("Enter your favorite teacher: ");
		String teacher=scan.nextLine();
		
		System.out.println("Enter your Hobby: ");
		String hobby=scan.nextLine();
		
		System.out.println("Enter your daily reading time in a minutes: ");
		byte readingTime=scan.nextByte();
		
		System.out.println("Enter your CGPA: ");
		double cgpa=scan.nextDouble();
		
		System.out.println("Enter no of sibilings: ");
		short noofsib=scan.nextShort();
		
		System.out.println("Student Information");
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Height: "+height);
		System.out.println("isstudent: "+isstudent);
		System.out.println("Aadhar Number: "+aadhar);
		System.out.println("Favorite Teacher: "+teacher);
		System.out.println("Hobby : "+hobby);
		System.out.println("Reading time: "+readingTime);
		System.out.println("cgpa: "+cgpa);
		System.out.println("Siblings: "+noofsib);
	}

}
