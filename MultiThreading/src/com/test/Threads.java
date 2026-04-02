package com.test;

public class Threads extends Thread{
	
	
	public void run()
	{
		try
		{
			for(int i=0;i<5;i++)
			{
				System.out.println("Current Thread : "+Thread.currentThread().getName()+i);
				Thread.sleep(1000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
