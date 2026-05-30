package com.practice.three;

public class B extends A {
	
	public B() {
		this(30);
		System.out.println("consydg....B");
	}

	public B(int i) {
		this("abc");
		System.out.println("B...int");
	}

	public B(String string) {
		System.out.println("b...string");
	}

}
