package org.tnsif.cg.c2tc.oops;

class Employee5
{
	int employeeId;
	String employeename;
	String department;
	double salary;
	
	//Default Constructor
	Employee5() 
	{
		
	}
	
	// Constructor with 2 parameters
	Employee5(int employeeId,String employeename)
	{
		this.employeeId=employeeId;
		this.employeename=employeename;
	}
	
	// Constructor with 3 parameters
	Employee5(int employeeId,String employeename,String department)
	{
		this.employeeId=employeeId;
		this.employeename=employeename;
		this.department=department;
	}
	
	// Constructor with 4 parameters
		Employee5(int employeeId,String employeename,String department,double salary)
		{
			this.employeeId=employeeId;
			this.employeename=employeename;
			this.department=department;
			this.salary=salary;
		}
		
		void displayDetails()
		{
			System.out.println("Employee Id: "+employeeId);
			System.out.println("Employee Name: "+employeename);
			System.out.println("Department :"+department);
			System.out.println("Salary:  "+ salary);
			System.out.println("--------------------");
		}
}

public class ConstructorOverLoadingDemo {

	public static void main(String[] args) {
		Employee5 emp1=new Employee5();
		
		Employee5 emp2=new Employee5(101, "Lokesh", "Sales");
		
		Employee5 emp3=new Employee5(102, "Hema");
		
		Employee5 emp4=new Employee5(103,"Sushma","HR",34000.0);
		
		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
		emp4.displayDetails();

	}

}
