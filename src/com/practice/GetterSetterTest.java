package com.practice;

public class GetterSetterTest {
	
	public static void main(String[] args) {
		
		GetterSetterDemo demo = new GetterSetterDemo();
		demo.setRollno(12345);
		demo.setName("Swapnil");
		demo.setAddress("Warora");
		
		System.out.println(demo.getRollno());
		System.out.println(demo.getName());
		System.out.println(demo.getAddress());
	}

}
