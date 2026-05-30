package com.practice;

public class FinallyWithReturn {
	
	
	public int m1() {
		
		int x = 20;
		
		System.out.println("try---block");
		return x;
		
	}
	public static void main(String[] args) 
	{
		System.out.println("main method");
		FinallyWithReturn t= new FinallyWithReturn();
		int x = t.m1();
		System.out.println(x);
	}

}
