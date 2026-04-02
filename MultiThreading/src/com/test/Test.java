package com.test;

public class Test {
	public static void main(String[] args) {
		
		Threads t=new Threads();
		t.start();

		System.out.println("Main Thread : "+Thread.currentThread().getName());
		System.out.println("=====================");
		
		Threads2 myThread2=new Threads2();
		Thread t2=new Thread(myThread2);
		t2.start();
		
	}
}
