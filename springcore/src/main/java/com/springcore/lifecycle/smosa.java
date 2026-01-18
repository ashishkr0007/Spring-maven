package com.springcore.lifecycle;

public class smosa {
	private double price;

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		System.out.println("Setting price");
		this.price = price;
	}

	public smosa() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "smosa [price=" + price + "]";
	}
	

public void init() {
	System.out.println("Inside init method");
}


public void destroy() {
	System.out.println("Inside Destroy method");
}
	
	
	
}
