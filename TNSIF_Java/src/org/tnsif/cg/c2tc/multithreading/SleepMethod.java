package org.tnsif.cg.c2tc.multithreading;

class Sleep extends Thread
{
	public void run()
	{
		for(int i=0;i<5;i++)
		{
			System.out.println("Sleep ID: "+Thread.currentThread().getId());
			try
			{
				sleep(2000);
			}catch (Exception e)
			{
				System.out.println(e);
			}
		}
	}
}
public class SleepMethod {

	public static void main(String[] args) {
		Sleep obj=new Sleep();
		obj.start();

	}

}
