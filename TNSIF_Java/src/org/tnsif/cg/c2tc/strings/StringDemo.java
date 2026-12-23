package org.tnsif.cg.c2tc.strings;

public class StringDemo {

	public static void main(String[] args) {
		String s1="Hellow World";
		String s2="Hellow World";
		String s3="Greetings";
		String s4=new String("Greetings");
		String s5="Hellow World";
		
		if (s3==s4) // == compare address or reference
		{
			System.out.println("Reference point to same object");
		}
		else
		{
			System.out.println("Reference point to different object");
		}

	}

}
