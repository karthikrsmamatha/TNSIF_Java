package org.tnsif.cg.c2tc.multithreading;

class Eclipse extends Thread
{
	public void run()
	{
		System.out.println("Eclipse ID: "+Thread.currentThread().getId());
	}
}

class OneNote extends Thread
{
	public void run()
	{
		System.out.println("OneNote ID: "+Thread.currentThread().getId());
	}
}

class Chrome extends Thread
{
	public void run()
	{
		System.out.println("Chrome ID: "+Thread.currentThread().getId());
	}
}


public class ExtendingThreads {

	public static void main(String[] args) {
		Eclipse obj=new Eclipse();
		obj.start();
		
		OneNote obj1=new OneNote();
		obj1.start();
		
		Chrome obj2=new Chrome();
		obj2.start();
		
		System.out.println("Main method thread ID is : "+Thread.currentThread().getId());

	}

}
