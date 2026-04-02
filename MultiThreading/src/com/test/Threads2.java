package com.test;

public class Threads2 implements Runnable {
	
	public void run()
	{
		try
		{
			System.out.println("MIN Priority : "+Thread.MIN_PRIORITY);
			Thread.sleep(1000);
			System.out.println("NORM Priority : "+Thread.NORM_PRIORITY);
			Thread.sleep(1000);
			System.out.println("MAX Priority : "+Thread.MAX_PRIORITY);
			
		}
		catch(Exception e)
		{
			System.out.println("Exception caught : "+e);
		}
	}

}
