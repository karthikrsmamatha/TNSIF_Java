package org.tnsif.cg.c2tc.javabasics;

public class VariableDemo {
	int price=490; // instance variable
			
	void print()
	{
		String msg="Thank you for shopping"; //local variable
		System.out.println(msg);
	}
	
	static String message="Welcome to Capgemini coding centre";

	public static void main(String[] args) {
		VariableDemo obj =new VariableDemo();
		System.out.println(obj.price);
		System.out.println(message);
		obj.print();
	}

}
