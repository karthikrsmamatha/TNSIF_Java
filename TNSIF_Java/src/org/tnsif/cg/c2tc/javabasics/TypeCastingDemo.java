package org.tnsif.cg.c2tc.javabasics;

public class TypeCastingDemo {

	public static void main(String[] args) {
		
		//Implicit casting
		
		// shopping cart
		
		int quanity=3;
		double pricePerItem=99.50;
		double totalPrice=quanity*pricePerItem; // int -> double automatically
		
		//Explicit casting
		
		double discount=10.75;
		int roundedDiscount=(int)discount; //explicit
		double finalAmount=totalPrice-roundedDiscount;
		
		System.out.println("Online Shopping Summary");
		System.out.println("Itmes Bought:"+quanity);
		System.out.println("Price per Item:"+pricePerItem);
		System.out.println("Total Price:"+totalPrice);
		System.out.println("Discount:"+discount);
		System.out.println("Rounded Discount:"+roundedDiscount);
		System.out.println("Final Amount:"+finalAmount);
	}

}
