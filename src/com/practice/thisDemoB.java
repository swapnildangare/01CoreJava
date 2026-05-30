package com.practice;

public class thisDemoB extends thisDemoA{
	
	public thisDemoB() 
	{
		
		this(30);
		System.out.println("const--B--Default");
	}

	public thisDemoB(int i) {
		this("abc");
		System.out.println("const--b--int");
	}

	public thisDemoB(String string) {
		System.out.println("const--b--String");
	}

}
