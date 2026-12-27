package org.tnsif.cg.c2tc.lambdaexp;

import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.function.Consumer;

public class SupplierPredicateConsumerDemo {

	public static void main(String[] args) {
		//Supplier :Generate booking ID
		Supplier<String> bookingId=()->"MOV12345";
		
		//Predicate :checks customer' age
		Predicate<Integer> checkAge=age->age>=18;
		
		//Consumer :displays booking confirmation
		Consumer<String> confirmation=id->System.out.println("Booking confirmed:"+id);
		
		int age=20;
		System.out.println("Booking Id: "+bookingId.get());
		
		if(checkAge.test(age))
		{
			confirmation.accept(bookingId.get());
		}
		else
		{
			System.out.println("Booking not allowed");
		}
	}

}
