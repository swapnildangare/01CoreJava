package com.practice;

public class GetterSetterDemo {
	
	private int rollno;
	private String name;
	private String address;
	
	
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setRollno(int rollno) {
		this.rollno=rollno;
		
	}
	
	public int getRollno()
	{
		return rollno;
		
	}

	public void setName(String name) {
		
		this.name=name;
	}
	public String getName() {
		return name;
	}
}
