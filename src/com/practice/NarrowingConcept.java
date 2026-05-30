package com.practice;

public class NarrowingConcept {
	
	public void m1(Object o)
	{
		System.out.println("m1---object");
	}
	public void m1(String s)
	{
		System.out.println("m1----string");
	}

	public void m1(NarrowingConcept a)
	{
		System.out.println("m1---a");
	}
}
