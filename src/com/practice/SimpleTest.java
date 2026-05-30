package com.practice;



public class SimpleTest
{
	private int param;

	public SimpleTest(int param) {
		this.param = param;
	}


	public void testMethodOne() {
		int opValue = param + 1;
		System.out.println("Test method one output: " + opValue);
	}

	
	public void testMethodTwo() {
		int opValue = param + 2;
		System.out.println("Test method two output: " + opValue);
	}
	

}


