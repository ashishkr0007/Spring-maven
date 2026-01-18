package com.springcore.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcore.consijection.Person;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("XML lifecycle ");
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/lifecycle/config.xml");
		smosa s1 = (smosa) context.getBean("s1");
		System.out.println(s1);
	//registring shutdown hook using AbstractApplication....
		context.registerShutdownHook();
		
		System.out.println("--------------------------------------");
		pepsi p1 = (pepsi) context.getBean("p1");
		System.out.println(p1);
		
		System.out.println("--------------------------------------");
		chips c1 = (chips) context.getBean("chips");
		System.out.println(c1);
	}

}
