package com.springcore.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class pepsi implements InitializingBean,DisposableBean {
private double price;

public double getPrice() {
	return price;
}

public void setPrice(double price) {
	System.out.println("Setting pepsi price");
	this.price = price;
}

public pepsi() {
	super();
	// TODO Auto-generated constructor stub
}

@Override
public String toString() {
	return "pepsi [price=" + price + "]";
}

public void afterPropertiesSet() throws Exception {
	// TODO Auto-generated method stub
	//init-method
	System.out.println("taking pepsi: INIT");
}

public void destroy() throws Exception {
	// TODO Auto-generated method stub
	//Destroy-method
		System.out.println("Putting back pepsi: DESTROY");
}
}
