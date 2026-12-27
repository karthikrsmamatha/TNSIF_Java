package org.tnsif.cg.c2tc.lambdaexp;

@FunctionalInterface
interface Salary1
{
	double calculate(double salary, double bonusPercent);
}
public class LambdaWithTwoPara {

	public static void main(String[] args) {
		Salary1 Totalsal = (salary,bonusPercent)->salary+(salary*bonusPercent/100);
		double result=Totalsal.calculate(40000, 10);
		System.out.println("Totl Salary after bonus :"+result);

	}

}
