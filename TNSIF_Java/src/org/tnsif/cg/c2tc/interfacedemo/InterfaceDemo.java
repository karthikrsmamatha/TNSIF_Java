package org.tnsif.cg.c2tc.interfacedemo;

public class InterfaceDemo {

	public static void main(String[] args) {
		Bank bank1=new SBI();
		Bank bank2=new HDFC();
		
		bank1.depoist(3000);
		bank1.withDraw(2000);
		System.out.println("SBI Interest : "+bank1.getInterestRate()+ "%");
		
		System.out.println("---------------");
		
		bank2.depoist(3000);
		bank2.withDraw(2000);
		System.out.println("HDFC Interest : "+bank2.getInterestRate()+ "%");

	}

}
